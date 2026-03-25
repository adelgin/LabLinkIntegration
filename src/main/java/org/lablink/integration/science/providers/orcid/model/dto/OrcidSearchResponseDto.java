package org.lablink.integration.science.providers.orcid.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrcidSearchResponseDto {
    @JsonProperty("expanded-result")
    private List<ExpandedResult> expandedResults;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ExpandedResult {
        @JsonProperty("orcid-id")
        private String orcidId;

        @JsonProperty("given-names")
        private String givenNames;

        @JsonProperty("family-names")
        private String familyNames;

        @JsonProperty("institution-name")
        private List<String> institutionNames;
    }
}