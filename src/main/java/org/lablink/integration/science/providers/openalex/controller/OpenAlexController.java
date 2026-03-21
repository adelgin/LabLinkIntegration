package org.lablink.integration.science.providers.openalex.controller;

import io.swagger.v3.oas.annotations.Operation;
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

    @Operation(
            summary = "Получить профиль пользователя из openalex по orcid",
            description = "Возвращает профиль сотрудника из openalex api"
    )
    @GetMapping("/{id}")
    public OpenAlexPersonDto getOrcidData(@PathVariable String id) {
        return openAlexProvider.fetchData(id);
    }
}
