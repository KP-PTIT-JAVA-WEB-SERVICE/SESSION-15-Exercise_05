package com.quickpay.controller;

import com.quickpay.dto.AuthRequest;
import com.quickpay.dto.AuthResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final PasswordEncoder passwordEncoder;

    private final Map<String, String> users =
            new ConcurrentHashMap<>();

    public AuthController(
            PasswordEncoder passwordEncoder) {

        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody AuthRequest request) {

        if (users.containsKey(
                request.getUsername())) {

            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(
                            new AuthResponse(
                                    409,
                                    "Username đã tồn tại"
                            )
                    );
        }

        String encodedPassword =
                passwordEncoder.encode(
                        request.getPassword()
                );

        users.put(
                request.getUsername(),
                encodedPassword
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        new AuthResponse(
                                201,
                                "Đăng ký thành công"
                        )
                );
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody AuthRequest request) {

        String storedPassword =
                users.get(
                        request.getUsername()
                );

        if (storedPassword == null ||
                !passwordEncoder.matches(
                        request.getPassword(),
                        storedPassword
                )) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(
                            new AuthResponse(
                                    401,
                                    "Sai tài khoản hoặc mật khẩu"
                            )
                    );
        }

        return ResponseEntity.ok(
                new AuthResponse(
                        200,
                        "Đăng nhập thành công"
                )
        );
    }
}