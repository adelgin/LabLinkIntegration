package org.lablink.integration.science.model.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;
import java.util.Set;

/**
 * Класс содержащий полный профиль научного сотрудника с его организациями и научными работами
 */
@Data
@Builder
public class ScienceFullProfileDto {
    private String orcid;
    private String firstName;
    private String lastName;

    private Metrics metrics;
    private List<InstitutionDto> institutions;
    private List<TopicDto> topics;
    private Set<WorkDto> works;

    @Data @Builder
    public static class Metrics {
        private Integer hIndex;
        private Integer i10Index;
        private Integer totalWorksCount;
        private Integer totalCitedCount;
    }

    @Data @Builder
    public static class WorkDto {
        private String doi;
        private String title;
        private String journalTitle;
        private Integer year;
        private String url;
        private String source;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof WorkDto workDto)) return false;
            if (doi == null || workDto.doi == null) return false;
            return doi.equalsIgnoreCase(workDto.doi);
        }

        @Override
        public int hashCode() {
            return doi != null ? doi.toLowerCase().hashCode() : 0;
        }
    }

    @Data @Builder
    public static class InstitutionDto {
        private String name;
        private String countryCode;
    }

    @Data @Builder
    public static class TopicDto {
        private String name;
        private String field;
    }
}
