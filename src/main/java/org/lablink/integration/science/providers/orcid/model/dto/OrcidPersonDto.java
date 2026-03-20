package org.lablink.integration.science.providers.orcid.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrcidPersonDto {

    private OrcidName name;

    @JsonProperty("researcher-urls")
    private OrcidUrls researcherUrls;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class OrcidName {
        @JsonProperty("given-names")
        private ValueWrapper givenNames;

        @JsonProperty("family-name")
        private ValueWrapper familyName;
    }

    @Data
    public static class ValueWrapper {
        private String value;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class OrcidUrls {
        @JsonProperty("researcher-url")
        private List<Object> urls;
    }
}
