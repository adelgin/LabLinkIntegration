package org.lablink.integration;

import org.junit.jupiter.api.Test;
import org.lablink.integration.science.providers.orcid.OrcidProvider;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidFullDataDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class OrcidProviderIntegrationTest {

    @Autowired
    private OrcidProvider orcidProvider;

    @Test
    void assembleData_shouldReturnFullProfile_forKnownOrcid() {
        String knownOrcid = "0000-0003-0066-7465";

        OrcidFullDataDto result = orcidProvider.assembleData(knownOrcid);

        assertThat(result).isNotNull();
        assertThat(result.getPerson()).isNotNull();
        assertThat(result.getPerson().getName()).isNotNull();
        assertThat(result.getPerson().getName().getGivenNames().getValue()).isNotBlank();
        assertThat(result.getWorks()).isNotNull();
    }
}