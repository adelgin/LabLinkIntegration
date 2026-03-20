package org.lablink.integration.science.providers.openalex.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenAlexPersonDto {

    private List<AuthorResult> results;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AuthorResult {
        private String id;
        @JsonProperty("display_name")
        private String displayName;
        @JsonProperty("works_count")
        private Integer worksCount;
        @JsonProperty("cited_by_count")
        private Integer citedByCount;
        @JsonProperty("summary_stats")
        private SummaryStats summaryStats;
        private List<Topic> topics;
        @JsonProperty("last_known_institutions")
        private List<Institution> institutions;
        @JsonProperty("counts_by_year")
        private List<YearStat> countsByYear;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class NameIdDto {
        private String id;
        @JsonProperty("display_name")
        private String displayName;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Topic {
        private String id;
        @JsonProperty("display_name")
        private String displayName;
        private Integer count;

        private NameIdDto field;
        private NameIdDto subfield;
        private NameIdDto domain;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Institution {
        private String id;
        @JsonProperty("display_name")
        private String displayName;
        @JsonProperty("country_code")
        private String countryCode;
        private String type;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SummaryStats {
        @JsonProperty("h_index")
        private Integer hIndex;
        @JsonProperty("i10_index")
        private Integer i10Index;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class YearStat {
        private Integer year;
        @JsonProperty("works_count")
        private Integer worksCount;
        @JsonProperty("cited_by_count")
        private Integer citedByCount;
    }
}