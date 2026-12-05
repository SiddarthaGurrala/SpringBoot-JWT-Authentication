
package com.example.userauth.controller;

import com.example.userauth.dto.SignupRequest;
import com.example.userauth.dto.LoginRequest;
import com.example.userauth.service.UserService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Authentication", description = "Signup, login and user profile APIs")
public class UserController {

    private final UserService userService;

    // Constructor injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Signup API
    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account using username and password"
    )
    @PostMapping("/signup")
    public ResponseEntity<?> signup(
            @Valid @RequestBody SignupRequest request) {

        userService.signup(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "message", "User registered successfully"
                ));
    }

    // Login API
    @Operation(
            summary = "Login user",
            description = "Validates user credentials and returns a JWT authentication token"
    )
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest request) {

        String token = userService.login(request);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful",
                        "token", token
                )
        );
    }

    // Protected Profile API
    @Operation(
            summary = "Get user profile",
            description = "Returns the profile of the authenticated user",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @GetMapping("/profile")
    public ResponseEntity<?> profile(
            Authentication authentication) {

        String username = authentication.getName();

        return ResponseEntity.ok(
                Map.of(
                        "message", "Welcome to your profile",
                        "username", username
                )
        );
    }
}
