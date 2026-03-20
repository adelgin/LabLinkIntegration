package org.lablink.integration.science.providers.orcid;

import org.lablink.integration.science.core.AbstractScienceProvider;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidFullDataDto;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidPersonDto;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidWorksDto;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OrcidProvider extends AbstractScienceProvider<OrcidFullDataDto> {
    public OrcidProvider(@Qualifier("orcidClient") RestClient restClient) {
        super(restClient);
    }

    @Override
    protected OrcidFullDataDto assembleData(String orcidId) {
        var person = executeGet("/{orcid}/person", OrcidPersonDto.class, orcidId);
        var works = executeGet("/{orcid}/works", OrcidWorksDto.class, orcidId);
        return new OrcidFullDataDto(person, works);
    }
}
