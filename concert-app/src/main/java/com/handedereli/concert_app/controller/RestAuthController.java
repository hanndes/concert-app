package com.handedereli.concert_app.controller;

import com.handedereli.concert_app.dto.request.LoginRequest;
import com.handedereli.concert_app.dto.response.LoginResponse;
import com.handedereli.concert_app.dto.request.SignUpRequest;
import com.handedereli.concert_app.dto.response.SignUpResponse;
import com.handedereli.concert_app.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class RestAuthController {

    private final AuthService authService;
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignUpResponse> signup(@RequestBody SignUpRequest signupRequest) {
    return ResponseEntity.ok(authService.signup(signupRequest));
    }
}
