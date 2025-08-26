/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.club;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ClubCreateDto {
    @NotBlank(message = "Name is required")
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    @NotBlank(message = "Logo URL is required")
    private String logoUrl;

    @NotNull(message = "Country ID is required")
    @Positive(message = "Country ID must be greater than 0")
    private Long countryId;

    @PastOrPresent(message = "Established at must be in the past or present")
    private LocalDate establishedAt;
}
