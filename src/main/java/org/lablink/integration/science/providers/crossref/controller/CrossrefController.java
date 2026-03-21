package org.lablink.integration.science.providers.crossref.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.lablink.integration.science.providers.crossref.CrossrefProvider;
import org.lablink.integration.science.providers.crossref.model.dto.CrossrefWorksDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("api/v1/integration/crossref")
public class CrossrefController {

    private final CrossrefProvider crossrefProvider;

    @Operation(
            summary = "Получить все работы преподавателя по orcid из crossref api",
            description = "Возвращает страницу преподавателя из crossref"
    )
    @GetMapping("/{id}")
    public CrossrefWorksDto getOrcidData(@PathVariable String id) {
        return crossrefProvider.fetchData(id);
    }
}
