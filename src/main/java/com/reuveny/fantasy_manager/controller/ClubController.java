/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.controller;

import com.reuveny.fantasy_manager.dto.ClubCreateDto;
import com.reuveny.fantasy_manager.dto.ClubUpdateDto;
import com.reuveny.fantasy_manager.model.Club;
import com.reuveny.fantasy_manager.service.ClubService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clubs")
@RequiredArgsConstructor
public class ClubController {
    private final ClubService clubService;

    @GetMapping
    public ResponseEntity<List<Club>> getAllClubs() {
        List<Club> clubs = clubService.getAllClubs();
        return ResponseEntity.ok(clubs);
    }

    @GetMapping("/{clubId}")
    public ResponseEntity<Club> getClubById(@PathVariable("clubId") Long clubId) {
        Club club = clubService.getClubById(clubId);
        return ResponseEntity.ok(club);
    }

    @PostMapping
    public ResponseEntity<Club> createClub(@RequestBody @Valid ClubCreateDto dto) {
        Club club = clubService.createClub(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(club);
    }

    @PutMapping("/{clubId}")
    public ResponseEntity<Club> updateClub(
            @PathVariable("clubId") Long clubId,
            @RequestBody @Valid ClubUpdateDto dto
    ) {
        Club club = clubService.updateClub(clubId, dto);
        return ResponseEntity.ok(club);
    }

    @DeleteMapping("/{clubId}")
    public ResponseEntity<Void> deleteClub(@PathVariable("clubId") Long clubId) {
        clubService.deleteClub(clubId);
        return ResponseEntity.noContent()
                             .build();
    }

    @PostMapping("/create-clubs")
    public ResponseEntity<List<Club>> createClubs(@RequestBody List<@Valid ClubCreateDto> dtos) {
        List<Club> clubs = clubService.createClubs(dtos);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(clubs);
    }

    @PostMapping("/{clubId}/players/{playerId}")
    public ResponseEntity<Club> addPlayerToClub(@PathVariable("clubId") Long clubId, @PathVariable("playerId") Long playerId) {
        Club club = clubService.addPlayerToClub(clubId, playerId);
        return ResponseEntity.ok(club);
    }

    @DeleteMapping("/{clubId}/players/{playerId}")
    public ResponseEntity<Club> removePlayerFromClub(@PathVariable("clubId") Long clubId, @PathVariable("playerId") Long playerId) {
        Club club = clubService.removePlayerFromClub(clubId, playerId);
        return ResponseEntity.ok(club);
    }
}
