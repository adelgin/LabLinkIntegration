package org.lablink.integration.science.providers.crossref.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CrossrefWorksDto {

    private String status;
    private Message message;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Message {
        @JsonProperty("total-results")
        private Integer totalResults;
        private List<WorkItem> items;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class WorkItem {
        @JsonProperty("DOI")
        private String doi;

        private List<String> title;

        @JsonProperty("container-title")
        private List<String> containerTitle;

        private String publisher;
        private String type;

        @JsonProperty("URL")
        private String url;

        private List<Author> author;

        private DateParts issued;

        @JsonProperty("is-referenced-by-count")
        private Integer citedByCount;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Author {
        @JsonProperty("ORCID")
        private String orcid;
        @JsonProperty("given")
        private String firstName;
        @JsonProperty("family")
        private String lastName;
        private String sequence;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DateParts {
        @JsonProperty("date-parts")
        private List<List<Integer>> dateParts;

        public Integer getYear() {
            if (dateParts != null && !dateParts.isEmpty() && !dateParts.get(0).isEmpty()) {
                return dateParts.get(0).get(0);
            }
            return null;
        }
    }
}
