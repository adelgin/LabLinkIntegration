package org.lablink.integration.science.providers.orcid.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrcidWorksDto {

    @JsonProperty("group")
    private List<WorkGroup> groups;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class WorkGroup {
        @JsonProperty("work-summary")
        private List<WorkSummary> workSummaries;

        @JsonProperty("external-ids")
        private ExternalIds externalIds;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class WorkSummary {
        private Title title;

        @JsonProperty("journal-title")
        private ValueWrapper journalTitle;

        @JsonProperty("publication-date")
        private PublicationDate publicationDate;

        private ValueWrapper url;
        private String type; // journal-article, и т.д.
    }

    @Data
    public static class Title {
        private ValueWrapper title;
    }

    @Data
    public static class PublicationDate {
        private ValueWrapper year;
        private ValueWrapper month;
        private ValueWrapper day;
    }

    @Data
    public static class ExternalIds {
        @JsonProperty("external-id")
        private List<ExternalIdItem> externalIdItems;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ExternalIdItem {
        @JsonProperty("external-id-type")
        private String type;

        @JsonProperty("external-id-value")
        private String value;
    }

    @Data
    public static class ValueWrapper {
        private String value;
    }
}
