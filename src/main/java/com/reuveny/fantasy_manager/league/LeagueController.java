/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.league;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/leagues")
@RequiredArgsConstructor
public class LeagueController {
    private final LeagueService leagueService;

    @GetMapping
    public ResponseEntity<List<League>> getAllLeagues() {
        List<League> leagues = leagueService.getAllLeagues();
        return ResponseEntity.ok(leagues);
    }

    @GetMapping("/{leagueId}")
    public ResponseEntity<League> getLeagueById(@PathVariable("leagueId") Long leagueId) {
        League league = leagueService.getLeagueById(leagueId);
        return ResponseEntity.ok(league);
    }

    @PostMapping
    public ResponseEntity<League> createLeague(@RequestBody @Valid LeagueCreateDto dto) {
        League league = leagueService.createLeague(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(league);
    }

    @PutMapping("/{leagueId}")
    public ResponseEntity<League> updateLeague(
            @PathVariable("leagueId") Long leagueId,
            @RequestBody @Valid LeagueUpdateDto dto
    ) {
        League league = leagueService.updateleague(leagueId, dto);
        return ResponseEntity.ok(league);
    }

    @DeleteMapping("/{leagueId}")
    public ResponseEntity<Void> deleteLeague(@PathVariable("leagueId") Long leagueId) {
        leagueService.deleteLeague(leagueId);
        return ResponseEntity.noContent()
                             .build();
    }
}
