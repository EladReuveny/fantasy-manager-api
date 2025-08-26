/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.competition;

import com.reuveny.fantasy_manager.util.enums.CompetitionType;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class CompetitionCreateDto {
    @NotBlank(message = "Name is required")
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    @NotBlank(message = "Logo URL is required")
    private String logoUrl;

    @PastOrPresent(message = "Established at must be in the past or present")
    private LocalDate establishedAt;

    @NotNull(message = "Competition type is required")
    private CompetitionType competitionType;

    @Positive(message = "Country ID must be greater than 0")
    private Long countryId;

    private List<Long> clubsIds;
}
