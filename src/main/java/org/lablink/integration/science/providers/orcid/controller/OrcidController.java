package org.lablink.integration.science.providers.orcid.controller;

import lombok.AllArgsConstructor;
import org.lablink.integration.science.providers.orcid.OrcidProvider;
import org.lablink.integration.science.providers.orcid.model.dto.OrcidFullDataDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/integration/orcid")
public class OrcidController {

    private final OrcidProvider orcidProvider;

    @GetMapping("/{id}")
    public OrcidFullDataDto getOrcidData(@PathVariable String id) {
        return orcidProvider.fetchData(id);
    }
}
