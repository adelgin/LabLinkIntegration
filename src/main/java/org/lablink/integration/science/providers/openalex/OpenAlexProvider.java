package org.lablink.integration.science.providers.openalex;

import org.lablink.integration.science.core.AbstractScienceProvider;
import org.lablink.integration.science.providers.openalex.model.dto.OpenAlexPersonDto;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidFullDataDto;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidPersonDto;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidWorksDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OpenAlexProvider extends AbstractScienceProvider<OpenAlexPersonDto> {
    public OpenAlexProvider(@Qualifier("openAlexClient") RestClient restClient) {
        super(restClient);
    }

    @Override
    protected OpenAlexPersonDto assembleData(String orcidId) {
        // Добавим префикс, иначе запрос к openalex не пройдёт!!!
        String filterValue = "orcid:" + orcidId;
        return executeGet("/authors?filter={filter}", OpenAlexPersonDto.class, filterValue);
    }
}
