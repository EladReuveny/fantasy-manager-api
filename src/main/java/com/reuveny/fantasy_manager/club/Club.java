/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.club;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.reuveny.fantasy_manager.country.Country;
import com.reuveny.fantasy_manager.league.League;
import com.reuveny.fantasy_manager.player.Player;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "clubs")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Club {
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

    @ManyToOne
    @JoinColumn(
            name = "country_id",
            nullable = false
    )
    @JsonIgnoreProperties("clubs")
    private Country country;

    @Column(
            nullable = false,
            updatable = false
    )
    private LocalDateTime establishedAt;

    @OneToMany(
            mappedBy = "club",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonIgnoreProperties("club")
    private List<Player> players;

    @ManyToMany(mappedBy = "clubs")
    private List<League> leagues;
}
