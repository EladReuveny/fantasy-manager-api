/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.controller;

import com.reuveny.fantasy_manager.dto.PlayerCreateDto;
import com.reuveny.fantasy_manager.dto.PlayerUpdateDto;
import com.reuveny.fantasy_manager.model.Player;
import com.reuveny.fantasy_manager.service.PlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/players")
@RequiredArgsConstructor
public class PlayerController {
    private final PlayerService playerService;

    @GetMapping
    public ResponseEntity<List<Player>> getAllPlayers() {
        List<Player> players = playerService.getAllPlayers();
        return ResponseEntity.ok(players);
    }

    @GetMapping("/{playerId}")
    public ResponseEntity<Player> getPlayerById(@PathVariable("playerId") Long playerId) {
        Player player = playerService.getPlayerById(playerId);
        return ResponseEntity.ok(player);
    }

    @PostMapping
    public ResponseEntity<Player> createPlayer(@RequestBody @Valid PlayerCreateDto dto) {
        Player player = playerService.createPlayer(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(player);
    }

    @PutMapping("/{playerId}")
    public ResponseEntity<Player> updatePlayer(
            @PathVariable("playerId") Long playerId,
            @RequestBody @Valid PlayerUpdateDto dto
    ) {
        Player player = playerService.updatePlayer(playerId, dto);
        return ResponseEntity.ok(player);
    }

    @DeleteMapping("/{playerId}")
    public ResponseEntity<Void> deletePlayer(@PathVariable("playerId") Long playerId) {
        playerService.deletePlayer(playerId);
        return ResponseEntity.noContent()
                             .build();
    }

    @PostMapping("/create-players")
    public ResponseEntity<List<Player>> createPlayers(@RequestBody List<@Valid PlayerCreateDto> dtos) {
        List<Player> players = playerService.createPlayers(dtos);
        return ResponseEntity.status(HttpStatus.CREATED).body(players);
    }

//    @GetMapping("/search")
//    public ResponseEntity<List<Player>> searchPlayers(@RequestParam(value = "name",required = false) String name,
//                                                       @RequestParam(value = "position",required = false) String position) {
//        List<Player> players = playerService.searchPlayers();
//        return ResponseEntity.ok(players);
//    }
}
