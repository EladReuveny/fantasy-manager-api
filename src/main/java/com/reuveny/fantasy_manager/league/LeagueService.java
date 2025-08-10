/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.league;

import com.reuveny.fantasy_manager.country.Country;
import com.reuveny.fantasy_manager.country.CountryService;
import com.reuveny.fantasy_manager.exception.ResourceAlreadyExistsException;
import com.reuveny.fantasy_manager.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeagueService {
    private final LeagueRepository leagueRepository;

    private final CountryService countryService;

    public List<League> getAllLeagues() {
        return leagueRepository.findAll();
    }

    public League getLeagueById(Long leagueId) {
        return leagueRepository.findById(leagueId)
                               .orElseThrow(() -> new ResourceNotFoundException(
                                       "League not found with id: " + leagueId));
    }

    public League createLeague(LeagueCreateDto dto) {
        League league = new League();
        if (leagueRepository.existsByName(dto.getName())) {
            throw new ResourceAlreadyExistsException(
                    "League name already exists with name: " + dto.getName());
        }
        league.setName(dto.getName());
        league.setLogoUrl(dto.getLogoUrl());
        if (dto.getEstablishedAt() != null) {
            league.setEstablishedAt(dto.getEstablishedAt());
        } else {
            league.setEstablishedAt(LocalDateTime.now());
        }
        if (dto.getCountryId() != null) {
            Country country = countryService.getCountryById(dto.getCountryId());
            league.setCountry(country);
        }
        return leagueRepository.save(league);
    }

    public void deleteLeague(Long leagueId) {
        League league = leagueRepository.findById(leagueId)
                                       .orElseThrow(() -> new ResourceNotFoundException(
                                               "League not found with id: " + leagueId));
        leagueRepository.delete(league);
    }

    public League updateleague(Long leagueId, LeagueUpdateDto dto) {
        League league = getLeagueById(leagueId);
        if (dto.getName() != null && !dto.getName()
                                         .isBlank()) {
            league.setName(dto.getName());
        }
        if (dto.getLogoUrl() != null && !dto.getLogoUrl()
                                            .isBlank()) {
            league.setLogoUrl(dto.getLogoUrl());
        }
        if (dto.getCountryId() != null) {
            Country country = countryService.getCountryById(dto.getCountryId());
            league.setCountry(country);
        }
        return leagueRepository.save(league);
    }
}
