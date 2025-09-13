/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.dto;

import com.reuveny.fantasy_manager.model.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateDto {
    @Email(message = "Email must be valid")
    @Size(
            min = 1,
            max = 50,
            message = "Email must be between 1 and 50 characters"
    )
    private String email;

    @Size(
            min = 5,
            max = 50,
            message = "Password must be between 5 and 50 characters"
    )
    private String password;

    private Role role;

    @Size(
            min = 1,
            max = 50,
            message = "User team name must be between 1 and 50 characters"
    )
    private String userTeamName;
}
