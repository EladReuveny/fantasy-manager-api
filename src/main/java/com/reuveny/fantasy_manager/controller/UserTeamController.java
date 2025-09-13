/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.controller;

import com.reuveny.fantasy_manager.dto.UserTeamUpdateDto;
import com.reuveny.fantasy_manager.model.UserTeam;
import com.reuveny.fantasy_manager.service.UserTeamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user-teams")
@RequiredArgsConstructor
public class UserTeamController {
    private final UserTeamService userTeamService;

    @GetMapping
    public ResponseEntity<List<UserTeam>> getAllUserTeams() {
        List<UserTeam> userTeams = userTeamService.getAllUserTeams();
        return ResponseEntity.ok(userTeams);
    }

    @GetMapping("/{userTeamId}")
    public ResponseEntity<UserTeam> getUserTeamById(@PathVariable("userTeamId") Long userTeamId) {
        UserTeam userTeam = userTeamService.getUserTeamById(userTeamId);
        return ResponseEntity.ok(userTeam);
    }

    @GetMapping("/name/{userTeamName}")
    public ResponseEntity<UserTeam> getUserTeamByName(
            @PathVariable("userTeamName") String userTeamName
    ) {
        UserTeam userTeam = userTeamService.getUserTeamByName(userTeamName);
        return ResponseEntity.ok(userTeam);
    }

    @PutMapping("{userTeamId}")
    public ResponseEntity<UserTeam> updateUserTeam(
            @PathVariable("userTeamId") Long userTeamId,
            @RequestBody @Valid UserTeamUpdateDto dto
    ) {
        UserTeam userTeam = userTeamService.updateUserTeam(userTeamId, dto);
        return ResponseEntity.ok(userTeam);
    }

    @PostMapping("{userTeamId}/players/{playerId}")
    public ResponseEntity<UserTeam> addPlayerToUserTeam(
            @PathVariable("userTeamId") Long userTeamId,
            @PathVariable("playerId") Long playerId
    ) {
        UserTeam userTeam = userTeamService.addPlayerToUserTeam(userTeamId, playerId);
        return ResponseEntity.ok(userTeam);
    }

    @DeleteMapping("{userTeamId}/players/{playerId}")
    public ResponseEntity<UserTeam> removePlayerFromUserTeam(
            @PathVariable("userTeamId") Long userTeamId,
            @PathVariable("playerId") Long playerId
    ) {
        UserTeam userTeam = userTeamService.removePlayerFromUserTeam(userTeamId, playerId);
        return ResponseEntity.ok(userTeam);
    }
}
