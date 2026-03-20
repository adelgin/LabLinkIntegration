package org.lablink.integration.science.providers.openalex.controller;

import lombok.AllArgsConstructor;
import org.lablink.integration.science.providers.openalex.OpenAlexProvider;
import org.lablink.integration.science.providers.openalex.model.dto.OpenAlexPersonDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/integration/openalex")
public class OpenAlexController {

    private final OpenAlexProvider openAlexProvider;

    @GetMapping("/{id}")
    public OpenAlexPersonDto getOrcidData(@PathVariable String id) {
        return openAlexProvider.fetchData(id);
    }
}
