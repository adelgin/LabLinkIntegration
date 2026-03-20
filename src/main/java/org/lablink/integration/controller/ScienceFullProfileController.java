package org.lablink.integration.controller;

import lombok.RequiredArgsConstructor;
import org.lablink.integration.science.model.dto.ScienceFullProfileDto;
import org.lablink.integration.science.service.ScienceAggregatorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/integration/full-profile")
@RequiredArgsConstructor
public class ScienceFullProfileController {

    private final ScienceAggregatorService aggregatorService;

    @GetMapping("/{orcid}")
    public ScienceFullProfileDto getFullProfile(@PathVariable String orcid) {
        return aggregatorService.aggregate(orcid);
    }
}
