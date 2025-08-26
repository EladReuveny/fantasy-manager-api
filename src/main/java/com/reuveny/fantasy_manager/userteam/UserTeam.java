/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.userteam;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.reuveny.fantasy_manager.player.Player;
import com.reuveny.fantasy_manager.user.User;
import com.reuveny.fantasy_manager.util.enums.Formation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "user_teams")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserTeam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            nullable = false,
            unique = true
    )
    private String name;

    @Column(nullable = false)
    private Integer overallRating = 0;

    @Column(nullable = false)
    private Double marketValue = 0.0;

    @Column(nullable = false)
    private Double budget = 250000000.0;

    @Column(nullable = false)
    private Integer points = 0;

    @Column(nullable = false)
    private Integer rank;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Formation formation = Formation.FOUR_THREE_THREE;

    @OneToOne(
            mappedBy = "userTeam"
    )
//    @Column(updatable = false)
    @JsonIgnoreProperties("userTeam")
    private User owner;

    @ManyToMany
    @JoinTable(
            name = "user_teams_players",
            joinColumns = @JoinColumn(name = "user_team_id"),
            inverseJoinColumns = @JoinColumn(name = "player_id")
    )
    @JsonIgnoreProperties("userTeams")
    private List<Player> players;

    @ManyToOne
    @JoinColumn(name = "captain_id")
    private Player captain;
}
