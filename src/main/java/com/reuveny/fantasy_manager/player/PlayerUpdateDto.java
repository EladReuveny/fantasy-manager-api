/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.player;

import com.reuveny.fantasy_manager.util.enums.Position;
import jakarta.validation.constraints.*;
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

    @Pattern(
            regexp = "^(https?://.*\\.(png|jpg|jpeg|gif|svg|webp)|/.*\\.(png|jpg|jpeg|gif|svg|webp)|data:image/(png|jpg|jpeg|gif|svg\\+xml|webp);base64,[A-Za-z0-9+/=]+)$",
            message = "\"Image URL Must be a valid image link (http(s), relative path, or base64-encoded image). Supported formats: PNG, JPG, JPEG, GIF, SVG, WEBP.\""
    )
    private String imageUrl;

    @Positive(message = "Club ID must be greater than 0")
    private Long clubId;

    @Positive(message = "Nationality ID must be greater than 0")
    private Long nationalityId;
}
