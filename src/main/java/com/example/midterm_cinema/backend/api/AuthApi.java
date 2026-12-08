package com.example.midterm_cinema.backend.api;

import com.example.midterm_cinema.backend.entity.User;
import com.example.midterm_cinema.backend.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import static com.example.midterm_cinema.backend.api.ApiDtos.Credentials;
import static com.example.midterm_cinema.backend.api.ApiDtos.UserView;

@RestController
@RequestMapping("/api/auth")
public class AuthApi {
    private final AuthService authService;
    private final ApiSupport apiSupport;

    public AuthApi(AuthService authService, ApiSupport apiSupport) {
        this.authService = authService;
        this.apiSupport = apiSupport;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Credentials credentials) {
        try {
            User signedIn =
                    authService.signIn(credentials.username(), credentials.password());
            return ResponseEntity.ok(apiSupport.userView(signedIn));
        } catch (IllegalArgumentException error) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", error.getMessage()));
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<UserView> signup(@RequestBody Credentials credentials) {
        User registered =
                authService.register(credentials.username(), credentials.password());
        return ResponseEntity.status(201)
                .body(apiSupport.userView(registered));
    }
}
