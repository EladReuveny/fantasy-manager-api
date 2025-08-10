/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.league;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LeagueCreateDto {
    @NotBlank(message = "Name is required")
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    @NotBlank(message = "Logo URL is required")
    @Pattern(
            regexp = "^(https?://.*\\.(png|jpg|jpeg|gif|svg|webp)|https?://[\\w\\-./]+|/.*\\.(png|jpg|jpeg|gif|svg|webp)|data:image/(png|jpg|jpeg|gif|svg\\+xml|webp);base64,[A-Za-z0-9+/=]+)$",
            message = "\"Logo URL Must be a valid image link (http(s), relative path, or base64-encoded image). Supported formats: PNG, JPG, JPEG, GIF, SVG, WEBP.\""
    )
    private String logoUrl;

    @PastOrPresent(message = "Established at must be in the past or present")
    private LocalDateTime establishedAt;

    @Positive(message = "Country ID must be greater than 0")
    private Long countryId;
}
