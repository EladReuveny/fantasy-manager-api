/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.club;

import com.reuveny.fantasy_manager.country.Country;
import com.reuveny.fantasy_manager.country.CountryService;
import com.reuveny.fantasy_manager.exception.ResourceAlreadyExistsException;
import com.reuveny.fantasy_manager.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClubService {
    private final ClubRepository clubRepository;

    private final CountryService countryService;

    public List<Club> getAllClubs() {
        return clubRepository.findAll();
    }

    public Club getClubById(Long clubId) {
        return clubRepository.findById(clubId)
                             .orElseThrow(() -> new ResourceNotFoundException(
                                     "Club not found with id: " + clubId));
    }

    public Club createClub(ClubCreateDto dto) {
        Club club = new Club();
        if (clubRepository.existsByName(dto.getName())) {
            throw new ResourceAlreadyExistsException(
                    "Club name already exists with name: " + dto.getName());
        }
        club.setName(dto.getName());
        club.setLogoUrl(dto.getLogoUrl());
        Country country = countryService.getCountryById(dto.getCountryId());
        club.setCountry(country);
        if (dto.getEstablishedAt() != null) {
            club.setEstablishedAt(dto.getEstablishedAt());
        } else {
            club.setEstablishedAt(LocalDate.now());
        }
        return clubRepository.save(club);
    }

    public void deleteClub(Long clubId) {
        Club club = clubRepository.findById(clubId)
                                  .orElseThrow(() -> new ResourceNotFoundException(
                                          "Club not found with id: " + clubId));
        clubRepository.delete(club);
    }

    public Club updateClub(Long clubId, ClubUpdateDto dto) {
        Club club = getClubById(clubId);
        if (dto.getName() != null && !dto.getName()
                                         .isBlank()) {
            if (!club.getName()
                     .equals(dto.getName()) && clubRepository.existsByName(dto.getName())) {
                throw new ResourceAlreadyExistsException(
                        "Club name already exists with name: " + dto.getName());
            }
            club.setName(dto.getName());
        }
        if (dto.getLogoUrl() != null && !dto.getLogoUrl()
                                            .isBlank()) {
            club.setLogoUrl(dto.getLogoUrl());
        }
        if (dto.getCountryId() != null) {
            Country country = countryService.getCountryById(dto.getCountryId());
            club.setCountry(country);
        }
        return clubRepository.save(club);
    }

    public List<Club> createClubs(List<ClubCreateDto> dtos) {
        List<Club> clubs = dtos.stream()
                               .map((createClubDto) -> createClub(createClubDto))
                               .toList()
                ;
        return clubRepository.saveAll(clubs);
    }
}
