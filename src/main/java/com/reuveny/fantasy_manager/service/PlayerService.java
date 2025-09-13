/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.service;

import com.reuveny.fantasy_manager.dto.PlayerCreateDto;
import com.reuveny.fantasy_manager.dto.PlayerUpdateDto;
import com.reuveny.fantasy_manager.exception.ResourceNotFoundException;
import com.reuveny.fantasy_manager.model.Club;
import com.reuveny.fantasy_manager.model.Country;
import com.reuveny.fantasy_manager.model.Player;
import com.reuveny.fantasy_manager.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {
    private final PlayerRepository playerRepository;

    private final ClubService clubService;

    private final CountryService countryService;

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Player getPlayerById(Long playerId) {
        return playerRepository.findById(playerId)
                               .orElseThrow(() -> new ResourceNotFoundException(
                                       "Player not found with id: " + playerId));
    }

    public Player createPlayer(PlayerCreateDto dto) {
        Player player = new Player();
        player.setName(dto.getName());
        player.setAge(dto.getAge());
        player.setPosition(dto.getPosition());
        player.setRating(dto.getRating());
        player.setMarketValue(dto.getMarketValue());
        player.setImageUrl(dto.getImageUrl());
        if (dto.getClubId() != null) {
            Club club = clubService.getClubById(dto.getClubId());
            player.setClub(club);
        }
        Country nationality = countryService.getCountryById(dto.getNationalityId());
        player.setNationality(nationality);
        return playerRepository.save(player);
    }

    public void deletePlayer(Long playerId) {
        Player player = playerRepository.findById(playerId)
                                        .orElseThrow(() -> new ResourceNotFoundException(
                                                "Player not found with id: " + playerId));
        playerRepository.delete(player);
    }

    public Player updatePlayer(Long playerId, PlayerUpdateDto dto) {
        Player player = getPlayerById(playerId);
        if (dto.getName() != null && !dto.getName()
                                         .isBlank()) {
            player.setName(dto.getName());
        }
        if (dto.getAge() != null) {
            player.setAge(dto.getAge());
        }
        if (dto.getPosition() != null) {
            player.setPosition(dto.getPosition());
        }
        if (dto.getRating() != null) {
            player.setRating(dto.getRating());
        }
        if (dto.getMarketValue() != null) {
            player.setMarketValue(dto.getMarketValue());
        }
        if (dto.getImageUrl() != null && !dto.getImageUrl()
                                             .isBlank()) {
            player.setImageUrl(dto.getImageUrl());
        }
        if (dto.getClubId() != null) {
            Club club = clubService.getClubById(dto.getClubId());
            player.setClub(club);
        } else {
            player.setClub(null);
        }
        if (dto.getNationalityId() != null) {
            Country nationality = countryService.getCountryById(dto.getNationalityId());
            player.setNationality(nationality);
        }
        return playerRepository.save(player);
    }

    public List<Player> createPlayers(List<PlayerCreateDto> dtos) {
        List<Player> players = dtos.stream()
                                   .map((createPlayerDto) -> createPlayer(createPlayerDto))
                                   .toList()
                ;
        return playerRepository.saveAll(players);
    }
}
