/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.club;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.reuveny.fantasy_manager.competition.Competition;
import com.reuveny.fantasy_manager.country.Country;
import com.reuveny.fantasy_manager.player.Player;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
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
    @JsonIgnoreProperties({"clubs", "competitions"})
    private Country country;

    @Column(
            nullable = false,
            updatable = false
    )
    private LocalDate establishedAt;

    @OneToMany(
            mappedBy = "club",
            cascade = CascadeType.ALL
    )
    @JsonIgnoreProperties("club")
    private List<Player> players;

    @ManyToMany(mappedBy = "clubs")
    @JsonIgnoreProperties("clubs")
    private List<Competition> competitions;
}
