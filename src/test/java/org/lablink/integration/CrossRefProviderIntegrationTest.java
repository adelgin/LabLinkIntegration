package org.lablink.integration;

import org.junit.jupiter.api.Test;
import org.lablink.integration.science.providers.crossref.CrossrefProvider;
import org.lablink.integration.science.providers.crossref.model.dto.CrossrefWorksDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CrossRefProviderIntegrationTest {

    @Autowired
    private CrossrefProvider crossrefProvider;

    @Test
    void assembleData_shouldReturnWorks_forKnownOrcid() {
        String knownOrcid = "0000-0003-0066-7465";

        CrossrefWorksDto result = crossrefProvider.assembleData(knownOrcid);

        assertThat(result).isNotNull();
        assertThat(result.getMessage()).isNotNull();
        assertThat(result.getMessage().getItems()).isNotNull();

        boolean hasDoi = result.getMessage().getItems().stream()
                .anyMatch(item -> item.getDoi() != null);
        assertThat(hasDoi).isTrue();
    }

    @Test
    void assembleData_shouldReturnEmptyWorks_forNonExistentOrcid() {
        String fakeOrcid = "0000-0000-0000-0000";

        CrossrefWorksDto result = crossrefProvider.assembleData(fakeOrcid);

        assertThat(result).isNotNull();
        assertThat(result.getMessage()).isNotNull();
        assertThat(result.getMessage().getItems()).isEmpty();
    }
}