/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.controller;

import com.reuveny.fantasy_manager.dto.CompetitionCreateDto;
import com.reuveny.fantasy_manager.dto.CompetitionUpdateDto;
import com.reuveny.fantasy_manager.model.Competition;
import com.reuveny.fantasy_manager.service.CompetitionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/competitions")
@RequiredArgsConstructor
public class CompetitionController {
    private final CompetitionService competitionService;

    @GetMapping
    public ResponseEntity<List<Competition>> getAllCompetitions() {
        List<Competition> competitions = competitionService.getAllCompetitions();
        return ResponseEntity.ok(competitions);
    }

    @GetMapping("/{competitionId}")
    public ResponseEntity<Competition> getCompetitionById(
            @PathVariable("competitionId") Long competitionId
    ) {
        Competition competition = competitionService.getCompetitionById(competitionId);
        return ResponseEntity.ok(competition);
    }

    @PostMapping
    public ResponseEntity<Competition> createCompetition(
            @RequestBody @Valid CompetitionCreateDto dto
    ) {
        Competition competition = competitionService.createCompetition(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(competition);
    }

    @PutMapping("/{competitionId}")
    public ResponseEntity<Competition> updateCompetition(
            @PathVariable("competitionId") Long competitionId,
            @RequestBody @Valid CompetitionUpdateDto dto
    ) {
        Competition competition = competitionService.updateCompetition(competitionId, dto);
        return ResponseEntity.ok(competition);
    }

    @DeleteMapping("/{competitionId}")
    public ResponseEntity<Void> deleteCompetition(
            @PathVariable("competitionId") Long competitionId
    ) {
        competitionService.deleteCompetition(competitionId);
        return ResponseEntity.noContent()
                             .build();
    }

    @PostMapping("/create-competitions")
    public ResponseEntity<List<Competition>> createCompetitions(
            @RequestBody List<@Valid CompetitionCreateDto> dtos
    ) {
        List<Competition> competitions = competitionService.createCompetitions(dtos);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(competitions);
    }

    @PostMapping("/{competitionId}/clubs/{clubId}")
    public ResponseEntity<Competition> addClubToCompetition(
            @PathVariable("competitionId") Long competitionId,
            @PathVariable("clubId") Long clubId
    ) {
        Competition competition = competitionService.addClubToCompetition(competitionId, clubId);
        return ResponseEntity.ok(competition);
    }

    @DeleteMapping("/{competitionId}/clubs/{clubId}")
    public ResponseEntity<Void> removeClubFromCompetition(
            @PathVariable("competitionId") Long competitionId,
            @PathVariable("clubId") Long clubId
    ) {
        Competition competition =
                competitionService.removeClubFromCompetition(competitionId, clubId);
        return ResponseEntity.noContent()
                             .build();
    }
}
