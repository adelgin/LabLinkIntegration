package org.lablink.integration.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.lablink.integration.science.model.dto.ScienceFullProfileDto;
import org.lablink.integration.science.service.ScienceAggregatorService;
import org.lablink.integration.science.service.ScienceSearchService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/integration/full-profile")
@RequiredArgsConstructor
public class ScienceFullProfileController {

    private final ScienceAggregatorService aggregatorService;
    private final ScienceSearchService searchService;

    @Operation(
            summary = "Возвращает полный профиль научного сотрудника с информацией обо всех его научных статьях из публичных API по orcid",
            description = "Возвращает унифицированный профиль пользователя"
    )
    @GetMapping("/{orcid}")
    public ScienceFullProfileDto getFullProfile(@PathVariable String orcid) {
        return aggregatorService.aggregate(orcid);
    }

    @Operation(
            summary = "Поиск и агрегация профиля по ФИО и учебному заведению",
            description = "Метод для первичной регистрации или поиска сотрудников вуза"
    )
    @GetMapping("/search")
    public ScienceFullProfileDto searchProfile(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam(defaultValue = "Kazan Federal University") String institution) {

        ScienceFullProfileDto result = searchService.searchAndAggregate(firstName, lastName, institution);

//        if (result == null) {
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Scientist not found in ORCID");
//        }
        return result;
    }
}
