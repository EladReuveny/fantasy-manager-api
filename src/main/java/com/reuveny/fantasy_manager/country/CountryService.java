/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.country;

import com.reuveny.fantasy_manager.exception.ResourceAlreadyExistsException;
import com.reuveny.fantasy_manager.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryService {
    private final CountryRepository countryRepository;

    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }

    public Country getCountryById(Long countryId) {
        return countryRepository.findById(countryId)
                                .orElseThrow(() -> new ResourceNotFoundException(
                                        "Country not found with id: " + countryId));
    }

    public Country createCountry(CountryCreateDto dto) {
        Country country = new Country();
        if (countryRepository.existsByName(dto.getName())) {
            throw new ResourceAlreadyExistsException(
                    "Country name already exists with name: " + dto.getName());
        }
        country.setName(dto.getName());
        if (countryRepository.existsByIsoCode(dto.getIsoCode())) {
            throw new ResourceAlreadyExistsException(
                    "Country isoCode already exists with isoCode: " + dto.getIsoCode());
        }
        country.setIsoCode(dto.getIsoCode());
        country.setFlagUrl(dto.getFlagUrl());
        return countryRepository.save(country);
    }

    public void deleteCountry(Long countryId) {
        Country country = countryRepository.findById(countryId)
                                           .orElseThrow(() -> new ResourceNotFoundException(
                                                   "Country not found with id: " + countryId));
        countryRepository.delete(country);
    }

    public Country updateCountry(Long countryId, CountryUpdateDto dto) {
        Country country = getCountryById(countryId);
        if (dto.getName() != null && !dto.getName()
                                         .isBlank()) {
            country.setName(dto.getName());
        }
        if (dto.getIsoCode() != null && !dto.getIsoCode()
                                            .isBlank()) {
            country.setIsoCode(dto.getIsoCode());
        }
        if (dto.getFlagUrl() != null && !dto.getFlagUrl()
                                            .isBlank()) {
            country.setFlagUrl(dto.getFlagUrl());
        }
        return countryRepository.save(country);
    }

    public List<Country> createCountries(List<CountryCreateDto> dtos) {
        List<Country> countries = dtos.stream()
                                      .map(countryCreateDto -> createCountry(countryCreateDto))
                                      .toList()
                ;
        return countryRepository.saveAll(countries);
    }
}
