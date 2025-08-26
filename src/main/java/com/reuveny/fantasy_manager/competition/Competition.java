/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.competition;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.reuveny.fantasy_manager.club.Club;
import com.reuveny.fantasy_manager.country.Country;
import com.reuveny.fantasy_manager.util.enums.CompetitionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "competitions")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Competition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            nullable = false,
            unique = true
    )
    private String name;

    @Column(
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String logoUrl;

    @Column(
            nullable = false,
            updatable = false
    )
    private LocalDate establishedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CompetitionType competitionType;

    @ManyToOne
    @JoinColumn(name = "country_id")
    @JsonIgnoreProperties(
            {
                    "competitions",
                    "clubs"
            }
    )
    private Country country;

    @ManyToMany
    @JoinTable(
            name = "competitions_clubs",
            joinColumns = @JoinColumn(name = "competition_id"),
            inverseJoinColumns = @JoinColumn(name = "club_id")
    )
    @JsonIgnoreProperties(
            {
                    "competitions",
                    "players"
            }
    )
    private List<Club> clubs;
}
