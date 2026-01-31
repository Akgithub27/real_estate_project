package com.realnest.controller;

import com.realnest.dto.AuthRequest;
import com.realnest.dto.AuthResponse;
import com.realnest.dto.UserDTO;
import com.realnest.entity.User;
import com.realnest.service.JwtTokenProvider;
import com.realnest.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class AuthController {

    private final UserService userService;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody AuthRequest authRequest) {
        try {
            User user = userService.registerUser(
                    authRequest.getEmail(),
                    authRequest.getEmail(),
                    authRequest.getPassword(),
                    authRequest.getRole(),
                    null
            );

            String token = jwtTokenProvider.generateToken(user.getId(), user.getEmail(), user.getRole());

            AuthResponse response = new AuthResponse();
            response.setToken(token);
            response.setUserId(user.getId());
            response.setEmail(user.getEmail());
            response.setRole(user.getRole());
            response.setMessage("User registered successfully");
            response.setSuccess(true);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException ex) {
            AuthResponse response = new AuthResponse();
            response.setMessage(ex.getMessage());
            response.setSuccess(false);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest authRequest) {
        try {
            User user = userService.authenticateUser(
                    authRequest.getEmail(),
                    authRequest.getPassword(),
                    authRequest.getRole()
            );

            String token = jwtTokenProvider.generateToken(user.getId(), user.getEmail(), user.getRole());

            AuthResponse response = new AuthResponse();
            response.setToken(token);
            response.setUserId(user.getId());
            response.setEmail(user.getEmail());
            response.setRole(user.getRole());
            response.setMessage("Login successful");
            response.setSuccess(true);

            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            AuthResponse response = new AuthResponse();
            response.setMessage("Invalid credentials");
            response.setSuccess(false);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @GetMapping("/me")
    public ResponseEntity<UserDTO> getCurrentUser(@RequestHeader("Authorization") String token) {
        try {
            String actualToken = token.substring(7);
            Long userId = jwtTokenProvider.getUserIdFromToken(actualToken);
            UserDTO user = userService.getUserById(userId);
            return ResponseEntity.ok(user);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
