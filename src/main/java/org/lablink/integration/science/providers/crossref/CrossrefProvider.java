package org.lablink.integration.science.providers.crossref;

import org.lablink.integration.science.core.AbstractScienceProvider;
import org.lablink.integration.science.providers.crossref.model.dto.CrossrefWorksDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class CrossrefProvider extends AbstractScienceProvider<CrossrefWorksDto> {

    private static final String BASE_URL = "https://api.crossref.org/works";

    protected CrossrefProvider(@Qualifier("openAlexClient") RestClient restClient) {
        super(restClient);
    }

    @Override
    public CrossrefWorksDto assembleData(String orcid) {
        String url = UriComponentsBuilder.fromUriString(BASE_URL)
                .queryParam("filter", "orcid:" + orcid)
                .queryParam("rows", 50)
                .toUriString();

        return executeGet(url, CrossrefWorksDto.class);
    }
}
