package org.lablink.integration;

import org.junit.jupiter.api.Test;
import org.lablink.integration.science.providers.openalex.OpenAlexProvider;
import org.lablink.integration.science.providers.openalex.model.dto.OpenAlexPersonDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class OpenAlexProviderIntegrationTest {

    @Autowired
    private OpenAlexProvider openAlexProvider;

    @Test
    void assembleData_shouldReturnAuthorData_forKnownOrcid() {
        String knownOrcid = "0000-0003-0066-7465";

        OpenAlexPersonDto result = openAlexProvider.assembleData(knownOrcid);

        assertThat(result).isNotNull();
        assertThat(result.getResults()).isNotEmpty();

        var author = result.getResults().get(0);
        assertThat(author.getDisplayName()).isNotBlank();
        assertThat(author.getWorksCount()).isGreaterThan(0);
        assertThat(author.getSummaryStats()).isNotNull();
    }

    @Test
    void assembleData_shouldReturnEmptyResults_forNonExistentOrcid() {
        String fakeOrcid = "0000-0000-0000-9999";

        OpenAlexPersonDto result = openAlexProvider.assembleData(fakeOrcid);

        assertThat(result).isNotNull();
        assertThat(result.getResults()).isEmpty();
    }
}
