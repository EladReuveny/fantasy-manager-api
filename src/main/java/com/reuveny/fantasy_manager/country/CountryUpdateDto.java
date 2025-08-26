/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.country;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CountryUpdateDto {
    @Size(
            min = 1,
            max = 50,
            message = "Name must be between 1 and 50 characters"
    )
    private String name;

    @Size(
            min = 2,
            max = 3,
            message = "ISO code must be between 2 and 3 characters"
    )
    private String isoCode;

    private String flagUrl;
}
