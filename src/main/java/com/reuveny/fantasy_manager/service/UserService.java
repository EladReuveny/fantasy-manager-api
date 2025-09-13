/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.service;

import com.reuveny.fantasy_manager.dto.UserSignInDto;
import com.reuveny.fantasy_manager.dto.UserSignUpDto;
import com.reuveny.fantasy_manager.dto.UserUpdateDto;
import com.reuveny.fantasy_manager.exception.ResourceAlreadyExistsException;
import com.reuveny.fantasy_manager.exception.ResourceNotFoundException;
import com.reuveny.fantasy_manager.model.User;
import com.reuveny.fantasy_manager.model.UserTeam;
import com.reuveny.fantasy_manager.model.enums.Role;
import com.reuveny.fantasy_manager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Value("${custom.admin.email.identifier}")
    private String adminEmailIdentifier;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                             .orElseThrow(() -> new ResourceNotFoundException(
                                     "User is not found with id: " + userId));
    }

    public User signUpUser(UserSignUpDto dto) {
        User user = new User();
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ResourceAlreadyExistsException(
                    "User email already exists with email: " + dto.getEmail());
        }
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        if (dto.getEmail()
               .contains(adminEmailIdentifier)) {
            user.setRole(Role.ADMIN);
        } else {
            user.setRole(Role.USER);
        }
        LocalDate currentTime = LocalDate.now();

        user.setCreatedAt(currentTime);
        UserTeam userTeam = new UserTeam();
        if (userRepository.existsByUserTeamName(dto.getUserTeamName())) {
            throw new ResourceAlreadyExistsException(
                    "User team name already exists with name: " + dto.getUserTeamName());
        }
        userTeam.setName(dto.getUserTeamName());
        userTeam.setRank((int) (userRepository.count() + 1));
        userTeam.setOwner(user);
        user.setUserTeam(userTeam);
        return userRepository.save(user);
    }

    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                                  .orElseThrow(() -> new ResourceNotFoundException(
                                          "User not found with id: " + userId));
        List<User> users = getAllUsers();
        for (User u : users) {
            if (u.getUserTeam()
                 .getRank() > user.getUserTeam()
                                  .getRank()) {
                u.getUserTeam()
                 .setRank(u.getUserTeam()
                           .getRank() - 1);
            }
        }
        userRepository.saveAll(users);
        userRepository.delete(user);
    }

    public User updateUser(Long userId, UserUpdateDto dto) {
        User user = getUserById(userId);
        if (dto.getEmail() != null && !dto.getEmail()
                                          .isBlank()) {
            user.setEmail(dto.getEmail());
        }
        if (dto.getPassword() != null && !dto.getPassword()
                                             .isBlank()) {
            user.setPassword(dto.getPassword());
        }
        if (dto.getRole() != null) {
            user.setRole(dto.getRole());
        }
        if (dto.getUserTeamName() != null && !dto.getUserTeamName()
                                                 .isBlank()) {
            if (userRepository.existsByUserTeamName(dto.getUserTeamName())) {
                throw new ResourceAlreadyExistsException(
                        "User team name already exists with name: " + dto.getUserTeamName());
            }
            user.getUserTeam()
                .setName(dto.getUserTeamName());
        }
        return userRepository.save(user);
    }

    public User signInUser(UserSignInDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                                  .orElseThrow(() -> new ResourceNotFoundException(
                                          "Email or password given are incorrect."));
        if (!Objects.equals(user.getPassword(), dto.getPassword())) {
            throw new ResourceNotFoundException("Email or password given are incorrect.");
        }
        return user;
    }
}
