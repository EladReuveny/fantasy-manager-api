/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.reuveny.fantasy_manager.model.enums.Position;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "players")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Position position;

    @Column(nullable = false)
    private Integer rating;

    @Column(nullable = false)
    private Double marketValue;

    @Column(
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "club_id")
    @JsonIgnoreProperties({"players", "competitions", "country"})
    private Club club;

    @ManyToOne
    @JoinColumn(name = "country_id", nullable = false)
    @JsonIgnoreProperties({"players", "clubs", "competitions"})
    private Country nationality;

    @ManyToMany(mappedBy = "players")
    @JsonIgnore
    private List<UserTeam> userTeams;
}
