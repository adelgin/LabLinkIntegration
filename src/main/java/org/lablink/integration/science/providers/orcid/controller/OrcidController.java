package org.lablink.integration.science.providers.orcid.controller;

import io.swagger.v3.oas.annotations.Operation;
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

    @Operation(
            summary = "Получить профиль пользователя из orcid по его id в системе orcid",
            description = "Возвращает профиль пользователя из orcid"
    )
    @GetMapping("/{id}")
    public OrcidFullDataDto getOrcidData(@PathVariable String id) {
        return orcidProvider.fetchData(id);
    }
}
