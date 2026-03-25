package org.lablink.integration.science.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.lablink.integration.common.util.TransliterationService;
import org.lablink.integration.science.model.dto.ScienceFullProfileDto;
import org.lablink.integration.science.providers.orcid.OrcidProvider;
import org.springframework.stereotype.Service;

@Slf4j
@AllArgsConstructor
@Service
public class ScienceSearchService {
    private final ScienceAggregatorService scienceAggregatorService;
    private final OrcidProvider orcidProvider;
    private final TransliterationService transliterationService;

    /**
     * Поиск по ФИО + Вуз с последующей агрегацией
     */
    public ScienceFullProfileDto searchAndAggregate(String firstName, String lastName, String institution) {
        String searchFirstName = transliterationService.isCyrillic(firstName) ? transliterationService.transliterate(firstName) : firstName;
        String searchLastName = transliterationService.isCyrillic(lastName) ? transliterationService.transliterate(lastName) : lastName;

        log.info("Searching profile for: {} {} (original: {} {})", searchFirstName, searchLastName, firstName, lastName);
        String orcid = orcidProvider.searchFirstOrcid(firstName, lastName, institution);

        if (orcid == null) {
            log.warn("No ORCID found for {} {} @ {}", firstName, lastName, institution);
            return null;
        }

        return scienceAggregatorService.aggregate(orcid);
    }
}
