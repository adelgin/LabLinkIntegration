package org.lablink.integration.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.lablink.integration.science.model.dto.ScienceFullProfileDto;
import org.lablink.integration.science.service.ScienceAggregatorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/integration/full-profile")
@RequiredArgsConstructor
public class ScienceFullProfileController {

    private final ScienceAggregatorService aggregatorService;

    @Operation(
            summary = "Возвращает полный профиль научного сотрудника с информацией обо всех его научных статьях из публичных API по orcid",
            description = "Возвращает унифицированный профиль пользователя"
    )
    @GetMapping("/{orcid}")
    public ScienceFullProfileDto getFullProfile(@PathVariable String orcid) {
        return aggregatorService.aggregate(orcid);
    }
}
