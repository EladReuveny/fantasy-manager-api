/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreateDto {
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(
            min = 5,
            max = 50,
            message = "Password must be between 5 and 50 characters"
    )
    private String password;

    @NotBlank(message = "User team name is required")
    @Size(
            min = 1,
            max = 50,
            message = "User team name must be between 1 and 50 characters"
    )
    private String userTeamName;
}
