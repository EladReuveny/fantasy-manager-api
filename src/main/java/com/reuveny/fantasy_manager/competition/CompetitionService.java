/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.competition;

import com.reuveny.fantasy_manager.club.Club;
import com.reuveny.fantasy_manager.club.ClubService;
import com.reuveny.fantasy_manager.country.Country;
import com.reuveny.fantasy_manager.country.CountryService;
import com.reuveny.fantasy_manager.exception.ResourceAlreadyExistsException;
import com.reuveny.fantasy_manager.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompetitionService {
    private final CompetitionRepository competitionRepository;

    private final CountryService countryService;

    private final ClubService clubService;

    public List<Competition> getAllCompetitions() {
        return competitionRepository.findAll();
    }

    public Competition getCompetitionById(Long competitionId) {
        return competitionRepository.findById(competitionId)
                                    .orElseThrow(() -> new ResourceNotFoundException(
                                            "Competition not found with id: " + competitionId));
    }

    public Competition createCompetition(CompetitionCreateDto dto) {
        Competition competition = new Competition();
        if (competitionRepository.existsByName(dto.getName())) {
            throw new ResourceAlreadyExistsException(
                    "Competition name already exists with name: " + dto.getName());
        }
        competition.setName(dto.getName());
        competition.setLogoUrl(dto.getLogoUrl());
        if (dto.getEstablishedAt() != null) {
            competition.setEstablishedAt(dto.getEstablishedAt());
        } else {
            competition.setEstablishedAt(LocalDate.now());
        }
        competition.setCompetitionType(dto.getCompetitionType());
        if (dto.getCountryId() != null) {
            Country country = countryService.getCountryById(dto.getCountryId());
            competition.setCountry(country);
        }
        if(dto.getClubsIds() != null) {
            List<Club> clubs = new ArrayList<>();
            for (Long clubId : dto.getClubsIds()) {
                Club club = clubService.getClubById(clubId);
                clubs.add(club);
            }
            competition.setClubs(clubs);
        }
        return competitionRepository.save(competition);
    }

    public void deleteCompetition(Long competitionId) {
        Competition competition = competitionRepository.findById(competitionId)
                                                       .orElseThrow(
                                                               () -> new ResourceNotFoundException(
                                                                       "Competition not found with id: " +
                                                                       competitionId));
        competitionRepository.delete(competition);
    }

    public Competition updateCompetition(Long competitionId, CompetitionUpdateDto dto) {
        Competition competition = getCompetitionById(competitionId);
        if (dto.getName() != null && !dto.getName()
                                         .isBlank()) {
            competition.setName(dto.getName());
        }
        if (dto.getLogoUrl() != null && !dto.getLogoUrl()
                                            .isBlank()) {
            competition.setLogoUrl(dto.getLogoUrl());
        }
        if (dto.getCompetitionType() != null) {
            competition.setCompetitionType(dto.getCompetitionType());
        }
        if (dto.getCountryId() != null) {
            Country country = countryService.getCountryById(dto.getCountryId());
            competition.setCountry(country);
        }
        if(dto.getClubsIds() != null) {
            List<Club> clubs = new ArrayList<>();
            for (Long clubId : dto.getClubsIds()) {
                Club club = clubService.getClubById(clubId);
                clubs.add(club);
            }
            competition.setClubs(clubs);
        }
        return competitionRepository.save(competition);
    }

    public List<Competition> createCompetitions(List<CompetitionCreateDto> dtos) {
        List<Competition> competitions = dtos.stream()
                                             .map((createCompetitionDto) -> createCompetition(
                                                     createCompetitionDto))
                                             .toList()
                ;
        return competitionRepository.saveAll(competitions);
    }

    public Competition addClubToCompetition(Long competitionId, Long clubId) {
        Competition competition = getCompetitionById(competitionId);
        Club club = clubService.getClubById(clubId);
        competition.getClubs().add(club);
        return competitionRepository.save(competition);
    }

    public Competition removeClubFromCompetition(Long competitionId, Long clubId) {
        Competition competition = getCompetitionById(competitionId);
        Club club = clubService.getClubById(clubId);
        competition.getClubs().remove(club);
        return competitionRepository.save(competition);
    }
}
