/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.service;

import com.reuveny.fantasy_manager.dto.UserTeamUpdateDto;
import com.reuveny.fantasy_manager.exception.ResourceAlreadyExistsException;
import com.reuveny.fantasy_manager.exception.ResourceNotFoundException;
import com.reuveny.fantasy_manager.model.Player;
import com.reuveny.fantasy_manager.model.UserTeam;
import com.reuveny.fantasy_manager.repository.UserTeamRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserTeamService {
    private static final Integer STARTING_PLAYERS_COUNT = 11;

    private final UserTeamRepository userTeamRepository;

    private final PlayerService playerService;

    public List<UserTeam> getAllUserTeams() {
        return userTeamRepository.findAll();
    }

    public UserTeam getUserTeamById(Long userTeamId) {
        return userTeamRepository.findById(userTeamId)
                                 .orElseThrow(() -> new ResourceNotFoundException(
                                         "UserTeam not found with id: " + userTeamId));
    }

    public UserTeam getUserTeamByName(String userTeamName) {
        return userTeamRepository.findByName(userTeamName)
                                 .orElseThrow(() -> new ResourceNotFoundException(
                                         "UserTeam not found with name: " + userTeamName));
    }

    @Transactional
    public UserTeam updateUserTeam(Long userTeamId, UserTeamUpdateDto dto) {
        UserTeam userTeam = getUserTeamById(userTeamId);
        if (dto.getName() != null) {
            if (userTeamRepository.existsByName(dto.getName())) {
                throw new ResourceAlreadyExistsException(
                        "UserTeam name already exists with name: " + dto.getName());
            }
            userTeam.setName(dto.getName());
        }
        if (dto.getFormation() != null) {
            userTeam.setFormation(dto.getFormation());
        }
        if (dto.getCaptainId() != null) {
            Player player = playerService.getPlayerById(dto.getCaptainId());
            userTeam.setCaptain(player);
        }
        return userTeamRepository.save(userTeam);
    }

    @Transactional
    public UserTeam addPlayerToUserTeam(Long userTeamId, Long playerId) {
        UserTeam userTeam = getUserTeamById(userTeamId);
        Player player = playerService.getPlayerById(playerId);
        if (userTeam.getPlayers()
                    .contains(player)) {
            throw new ResourceAlreadyExistsException(
                    "UserTeam already contains player with id: " + playerId);
        }
        if (userTeam.getPlayers()
                    .size() >= 11) {
            throw new IllegalArgumentException(
                    "UserTeam already has 11 players. Remove a player first.");
        }
        userTeam.getPlayers()
                .add(player);
        Integer newOverallRating =
                (userTeam.getOverallRating() + player.getRating()) / STARTING_PLAYERS_COUNT;
        userTeam.setOverallRating(newOverallRating);
        Double newMarketValue = userTeam.getMarketValue() + player.getMarketValue();
        userTeam.setMarketValue(newMarketValue);
        Double newBudget = userTeam.getBudget() - player.getMarketValue();
        if (newBudget < 0) {
            throw new IllegalArgumentException(
                    "Your team doesn't have enough budget confirm this purchase.");
        }
        userTeam.setBudget(newBudget);
        return userTeamRepository.save(userTeam);
    }

    @Transactional
    public UserTeam removePlayerFromUserTeam(Long userTeamId, Long playerId) {
        UserTeam userTeam = getUserTeamById(userTeamId);
        Player player = playerService.getPlayerById(playerId);
        if (!userTeam.getPlayers()
                     .contains(player)) {
            throw new ResourceNotFoundException(
                    "UserTeam doesn't contain player with id: " + playerId);
        } else {
            userTeam.getPlayers()
                    .remove(player);
            Integer newOverallRating =
                    (userTeam.getOverallRating() - player.getRating()) / STARTING_PLAYERS_COUNT;
            userTeam.setOverallRating(newOverallRating);
            Double newMarketValue = userTeam.getMarketValue() - player.getMarketValue();
            userTeam.setMarketValue(newMarketValue);
            Double newBudget = userTeam.getBudget() + player.getMarketValue();
            userTeam.setBudget(newBudget);
            return userTeamRepository.save(userTeam);
        }
    }
}
