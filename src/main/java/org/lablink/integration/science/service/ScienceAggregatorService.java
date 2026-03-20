package org.lablink.integration.science.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.lablink.integration.science.model.dto.ScienceFullProfileDto;
import org.lablink.integration.science.providers.crossref.CrossrefProvider;
import org.lablink.integration.science.providers.crossref.model.dto.CrossrefWorksDto;
import org.lablink.integration.science.providers.openalex.OpenAlexProvider;
import org.lablink.integration.science.providers.openalex.model.dto.OpenAlexPersonDto;
import org.lablink.integration.science.providers.orcid.OrcidProvider;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidFullDataDto;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StopWatch;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ScienceAggregatorService {

    private final OrcidProvider orcidProvider;
    private final OpenAlexProvider openAlexProvider;
    private final CrossrefProvider crossrefProvider;

    /**
     * Метод выполняющий три асинхронных запроса к orcid, openalex и crossref
     * Возвращает полный профиль пользователя
     * @param orcid String
     * @return ScienceFullProfileDto
     */
    @Cacheable(value = "science_profiles", key = "#orcid")
    public ScienceFullProfileDto aggregate(String orcid) {
        log.info("Fetching integrated science profile for ORCID: {}", orcid);
        StopWatch watch = new StopWatch("Profile Aggregation - " + orcid);

        watch.start("Parallel API Calls");

        CompletableFuture<OrcidFullDataDto> orcidFuture = CompletableFuture.supplyAsync(() -> {
            long start = System.currentTimeMillis();
            var data = orcidProvider.assembleData(orcid);
            log.debug("[ORCID] Data retrieved in {}ms", System.currentTimeMillis() - start);
            return data;
        }).exceptionally(ex -> {
            log.error("[ORCID] Failed to fetch data: {}", ex.getMessage());
            return null;
        });

        CompletableFuture<OpenAlexPersonDto> alexFuture = CompletableFuture.supplyAsync(() -> {
            long start = System.currentTimeMillis();
            var data = openAlexProvider.assembleData(orcid);
            log.debug("[OpenAlex] Data retrieved in {}ms", System.currentTimeMillis() - start);
            return data;
        }).exceptionally(ex -> {
            log.error("[OpenAlex] Failed to fetch data: {}", ex.getMessage());
            return null;
        });

        CompletableFuture<CrossrefWorksDto> crossFuture = CompletableFuture.supplyAsync(() -> {
            long start = System.currentTimeMillis();
            var data = crossrefProvider.assembleData(orcid);
            log.debug("[Crossref] Data retrieved in {}ms", System.currentTimeMillis() - start);
            return data;
        }).exceptionally(ex -> {
            log.error("[Crossref] Failed to fetch data: {}", ex.getMessage());
            return null;
        });

        CompletableFuture.allOf(orcidFuture, alexFuture, crossFuture).join();
        watch.stop();

        watch.start("Data Transformation & Deduplication");
        ScienceFullProfileDto profile = buildProfile(
                orcid,
                orcidFuture.join(),
                alexFuture.join(),
                crossFuture.join()
        );
        watch.stop();

        log.info("Aggregation completed for {}. Summary:\n{}", orcid, watch.prettyPrint());
        return profile;
    }

    private ScienceFullProfileDto buildProfile(String orcid,
                                               OrcidFullDataDto orcidData,
                                               OpenAlexPersonDto alexData,
                                               CrossrefWorksDto crossData) {

        var profileBuilder = ScienceFullProfileDto.builder().orcid(orcid);

        if (orcidData != null && orcidData.getPerson() != null) {
            var name = orcidData.getPerson().getName();
            profileBuilder.firstName(name.getGivenNames().getValue());
            profileBuilder.lastName(name.getFamilyName().getValue());
        }

        if (alexData != null && !alexData.getResults().isEmpty()) {
            var alexAuthor = alexData.getResults().get(0);

            profileBuilder.metrics(ScienceFullProfileDto.Metrics.builder()
                    .hIndex(alexAuthor.getSummaryStats().getHIndex())
                    .i10Index(alexAuthor.getSummaryStats().getI10Index())
                    .totalWorksCount(alexAuthor.getWorksCount())
                    .totalCitedCount(alexAuthor.getCitedByCount())
                    .build());

            profileBuilder.institutions(alexAuthor.getInstitutions().stream()
                    .map(i -> ScienceFullProfileDto.InstitutionDto.builder()
                            .name(i.getDisplayName())
                            .countryCode(i.getCountryCode())
                            .build())
                    .collect(Collectors.toList()));

            profileBuilder.topics(alexAuthor.getTopics().stream()
                    .map(t -> ScienceFullProfileDto.TopicDto.builder()
                            .name(t.getDisplayName())
                            .field(t.getField().getDisplayName())
                            .build())
                    .collect(Collectors.toList()));
        }

        Set<ScienceFullProfileDto.WorkDto> deduplicatedWorks = new HashSet<>();

        processCrossrefWorks(crossData, deduplicatedWorks);
        processOrcidWorks(orcidData, deduplicatedWorks);

        profileBuilder.works(deduplicatedWorks);
        log.debug("Total unique works identified: {}", deduplicatedWorks.size());

        return profileBuilder.build();
    }

    private void processCrossrefWorks(CrossrefWorksDto crossData, Set<ScienceFullProfileDto.WorkDto> works) {
        if (crossData == null || crossData.getMessage() == null) return;

        crossData.getMessage().getItems().stream()
                .filter(item -> item.getDoi() != null)
                .forEach(item -> works.add(ScienceFullProfileDto.WorkDto.builder()
                        .doi(item.getDoi().toLowerCase())
                        .title(item.getTitle() != null && !item.getTitle().isEmpty() ? item.getTitle().get(0) : "Untitled")
                        .journalTitle(item.getContainerTitle() != null && !item.getContainerTitle().isEmpty() ? item.getContainerTitle().get(0) : null)
                        .year(item.getIssued() != null ? item.getIssued().getYear() : null)
                        .url(item.getUrl())
                        .source("Crossref")
                        .build()));
    }

    private void processOrcidWorks(OrcidFullDataDto orcidData, Set<ScienceFullProfileDto.WorkDto> works) {
        if (orcidData == null || orcidData.getWorks() == null || orcidData.getWorks().getGroups() == null) return;

        orcidData.getWorks().getGroups().forEach(group -> {
            group.getExternalIds().getExternalIdItems().stream()
                    .filter(id -> "doi".equalsIgnoreCase(id.getType()))
                    .map(id -> id.getValue().toLowerCase().replace("https://doi.org/", ""))
                    .findFirst()
                    .ifPresent(doi -> {
                        var summary = group.getWorkSummaries().get(0);
                        works.add(ScienceFullProfileDto.WorkDto.builder()
                                .doi(doi)
                                .title(summary.getTitle().getTitle().getValue())
                                .journalTitle(summary.getJournalTitle() != null ? summary.getJournalTitle().getValue() : null)
                                .year(summary.getPublicationDate() != null ? Integer.parseInt(summary.getPublicationDate().getYear().getValue()) : null)
                                .source("ORCID")
                                .build());
                    });
        });
    }
}