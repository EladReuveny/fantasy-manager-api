/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.player;

import com.reuveny.fantasy_manager.util.enums.Position;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PlayerUpdateDto {
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    @Min(
            value = 16,
            message = "Age must be at least 16"
    )
    private Integer age;

    private Position position;

    @Min(
            value = 55,
            message = "Rating must be at least 55"
    )
    @Max(
            value = 100,
            message = "Rating must be at most 100"
    )
    private Integer rating;

    @Positive(message = "Market value must be greater than 0")
    private Double marketValue;

    @Positive(message = "Wage must be greater than 0")
    private Double wage;

    private String imageUrl;

    @Positive(message = "Club ID must be greater than 0")
    private Long clubId;

    @Positive(message = "Nationality ID must be greater than 0")
    private Long nationalityId;
}
