package com.eujan.eujan.controller;

import com.eujan.eujan.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import com.eujan.eujan.jwt.JwtUtil;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    
    private final AuthService authService;
    private final JwtUtil jwtUtil;
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body){
        authService.register(
            body.get("email"),
            body.get("password"),
            body.get("nickname")
        );
        return ResponseEntity.ok(Map.of("message","회원가입이 완료되었습니다."));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body){
        String token = authService.login(
            body.get("email"),
            body.get("password")
        );
        return ResponseEntity.ok(Map.of("token", token));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(@RequestHeader("Authorization") String token){
        String email = jwtUtil.getEmail(token.substring(7));
        return ResponseEntity.ok(Map.of("email", email));
    }
}
