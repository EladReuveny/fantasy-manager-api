/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.league;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.reuveny.fantasy_manager.club.Club;
import com.reuveny.fantasy_manager.country.Country;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "leagues")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class League {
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
    private LocalDateTime establishedAt;

    @ManyToOne
    @JoinColumn(name = "country_id")
    @JsonIgnoreProperties(
            {
                    "leagues",
                    "clubs"
            }
    )
    private Country country;

    @ManyToMany
    @JoinTable(
            name = "leagues_clubs",
            joinColumns = @JoinColumn(name = "league_id"),
            inverseJoinColumns = @JoinColumn(name = "club_id")
    )
    private List<Club> clubs;
}
