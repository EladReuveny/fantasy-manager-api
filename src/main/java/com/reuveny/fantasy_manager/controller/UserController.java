/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.controller;

import com.reuveny.fantasy_manager.dto.UserSignInDto;
import com.reuveny.fantasy_manager.dto.UserSignUpDto;
import com.reuveny.fantasy_manager.dto.UserUpdateDto;
import com.reuveny.fantasy_manager.model.User;
import com.reuveny.fantasy_manager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable("userId") Long userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.status(HttpStatus.OK)
                             .body(user);
    }

    @PostMapping("/sign-up")
    public ResponseEntity<User> signUpUser(@RequestBody @Valid UserSignUpDto dto) {
        User user = userService.signUpUser(dto);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<User> updateUser(
            @PathVariable("userId") Long userId,
            @RequestBody @Valid UserUpdateDto dto
    ) {
        User user = userService.updateUser(userId, dto);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable("userId") Long userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent()
                             .build();
    }

    @PostMapping("/sign-in")
    public ResponseEntity<User> signInUser(@RequestBody @Valid UserSignInDto dto) {
        User user = userService.signInUser(dto);
        return ResponseEntity.ok(user);
    }
}
