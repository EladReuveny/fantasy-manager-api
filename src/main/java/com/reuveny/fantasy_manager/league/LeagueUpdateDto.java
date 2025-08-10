/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.league;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LeagueUpdateDto {
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    @Pattern(
            regexp = "^(https?://.*\\.(png|jpg|jpeg|gif|svg|webp)|https?://[\\w\\-./]+|/.*\\.(png|jpg|jpeg|gif|svg|webp)|data:image/(png|jpg|jpeg|gif|svg\\+xml|webp);base64,[A-Za-z0-9+/=]+)$",
            message = "\"Logo URL Must be a valid image link (http(s), relative path, or base64-encoded image). Supported formats: PNG, JPG, JPEG, GIF, SVG, WEBP.\""
    )
    private String logoUrl;

    @Positive(message = "Country ID must be greater than 0")
    private Long countryId;
}
