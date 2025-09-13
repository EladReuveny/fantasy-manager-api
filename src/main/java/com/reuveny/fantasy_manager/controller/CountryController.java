/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.controller;

import com.reuveny.fantasy_manager.dto.CountryCreateDto;
import com.reuveny.fantasy_manager.dto.CountryUpdateDto;
import com.reuveny.fantasy_manager.model.Country;
import com.reuveny.fantasy_manager.service.CountryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/countries")
@RequiredArgsConstructor
public class CountryController {
    private final CountryService countryService;

    @GetMapping
    public ResponseEntity<List<Country>> getAllCountries() {
        List<Country> countries = countryService.getAllCountries();
        return ResponseEntity.ok(countries);
    }

    @GetMapping("/{countryId}")
    public ResponseEntity<Country> getCountryById(@PathVariable("countryId") Long countryId) {
        Country country = countryService.getCountryById(countryId);
        return ResponseEntity.ok(country);
    }

    @PostMapping
    public ResponseEntity<Country> createCountry(@RequestBody @Valid CountryCreateDto dto) {
        Country country = countryService.createCountry(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(country);
    }

    @PutMapping("/{countryId}")
    public ResponseEntity<Country> updateCountry(
            @PathVariable("countryId") Long countryId,
            @RequestBody @Valid CountryUpdateDto dto
    ) {
        Country country = countryService.updateCountry(countryId, dto);
        return ResponseEntity.ok(country);
    }

    @DeleteMapping("/{countryId}")
    public ResponseEntity<Void> deleteCountry(@PathVariable("countryId") Long countryId) {
        countryService.deleteCountry(countryId);
        return ResponseEntity.noContent()
                             .build();
    }

    @PostMapping("/create-countries")
    public ResponseEntity<List<Country>> createCountries(
            @RequestBody List<@Valid CountryCreateDto> dtos
    ) {
        List<Country> countries = countryService.createCountries(dtos);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(countries);
    }
}
