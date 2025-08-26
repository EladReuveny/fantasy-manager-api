/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.competition;

import com.reuveny.fantasy_manager.util.enums.CompetitionType;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class CompetitionUpdateDto {
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    private String logoUrl;

    private CompetitionType competitionType;

    @Positive(message = "Country ID must be greater than 0")
    private Long countryId;

    private List<Long> clubsIds;
}
