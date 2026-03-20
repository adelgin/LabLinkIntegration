package org.lablink.integration.science.providers.orcid.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class OrcidFullDataDto {
    public OrcidPersonDto person;
    public OrcidWorksDto works;
}
