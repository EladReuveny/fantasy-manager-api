/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.country;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CountryCreateDto {
    @NotBlank(message = "Name is required")
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    @NotBlank(message = "ISO code is required")
    @Size(
            min = 2,
            max = 3,
            message = "ISO code must be between 2 and 3 characters"
    )
    private String isoCode;

    @NotBlank(message = "Flag URL is required")
    @Pattern(
            regexp = "^(https?://.*\\.(png|jpg|jpeg|gif|svg|webp)|https?://[\\w\\-./]+|/.*\\.(png|jpg|jpeg|gif|svg|webp)|data:image/(png|jpg|jpeg|gif|svg\\+xml|webp);base64,[A-Za-z0-9+/=]+)$",
            message = "\"Flag URL Must be a valid image link (http(s), relative path, or base64-encoded image). Supported formats: PNG, JPG, JPEG, GIF, SVG, WEBP.\""
    )
    private String flagUrl;
}
