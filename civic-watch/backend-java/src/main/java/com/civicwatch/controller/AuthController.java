
package com.civicwatch.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.civicwatch.entity.UserEntity;
import com.civicwatch.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "https://civic-watch-psi.vercel.app"
})
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        try {
            UserEntity user = authService.login(
                    request.getEmail(),
                    request.getPassword()
            );

            return toResponse(user);

        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, e.getMessage()
            );
        }
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody AuthRequest request) {
        try {
            UserEntity user = authService.register(
                    request.getNama(),
                    request.getEmail(),
                    request.getPassword()
            );

            return toResponse(user);

        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, e.getMessage()
            );
        }
    }

    private AuthResponse toResponse(UserEntity user) {
        return new AuthResponse(
                user.getId(),
                user.getNama(),
                user.getEmail(),
                user.getRole()
        );
    }
}