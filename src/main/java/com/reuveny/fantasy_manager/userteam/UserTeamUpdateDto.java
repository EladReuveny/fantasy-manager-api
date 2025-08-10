/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.userteam;

import com.reuveny.fantasy_manager.util.enums.Formation;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserTeamUpdateDto {
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    @Positive(message = "Budget must be positive")
    private Double budget;

    @Positive(message = "Points must be positive")
    private Integer points;

    @Positive(message = "Rank must be positive")
    private Integer rank;

    private Formation formation;

    @Positive(message = "Captain ID must be greater than 0")
    private Long captainId;
}

