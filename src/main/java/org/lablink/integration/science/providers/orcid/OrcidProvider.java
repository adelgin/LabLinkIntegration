package org.lablink.integration.science.providers.orcid;

import lombok.extern.slf4j.Slf4j;
import org.lablink.integration.science.core.AbstractScienceProvider;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidFullDataDto;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidPersonDto;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidSearchResponseDto;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidWorksDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Slf4j
@Service
public class OrcidProvider extends AbstractScienceProvider<OrcidFullDataDto> {
    public OrcidProvider(@Qualifier("orcidClient") RestClient restClient) {
        super(restClient);
    }

    @Override
    public OrcidFullDataDto assembleData(String orcidId) {
        var person = executeGet("/{orcid}/person", OrcidPersonDto.class, orcidId);
        var works = executeGet("/{orcid}/works", OrcidWorksDto.class, orcidId);
        return new OrcidFullDataDto(person, works);
    }

    /**
     * Поиск первого подходящего ORCID по ФИО и вузу
     */
    public String searchFirstOrcid(String firstName, String lastName, String institution) {
        try {
            // Подготавливаем строку запроса с плюсами вместо пробелов
            String query = String.format("\"%s+%s\"+AND+\"%s\"", firstName, lastName, institution);

            // Используем ручное построение URI без автоматического кодирования
            String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8)
                    .replace("+", "%20")  // URLEncoder заменяет пробелы на +, а нам нужно %20
                    .replace("%22", "\""); // Кавычки оставляем как есть

            String url = String.format("/expanded-search/?q=%s&start=0&rows=1", encodedQuery);

            var response = restClient.get()
                    .uri(url)
                    .header("Accept", "application/json")
                    .retrieve()
                    .body(OrcidSearchResponseDto.class);

            if (response != null && response.getExpandedResults() != null && !response.getExpandedResults().isEmpty()) {
                return response.getExpandedResults().get(0).getOrcidId();
            }
        } catch (Exception e) {
            log.error("ORCID REQUEST FAILED: {}", e.getMessage());
        }
        return null;
    }
}
