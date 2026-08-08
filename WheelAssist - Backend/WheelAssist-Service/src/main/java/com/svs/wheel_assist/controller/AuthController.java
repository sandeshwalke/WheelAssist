package com.svs.wheel_assist.controller;

import com.svs.wheel_assist.dto.request.ForgotPasswordDTO;
import com.svs.wheel_assist.dto.request.LoginDTO;
import com.svs.wheel_assist.dto.request.ResetPasswordDTO;
import com.svs.wheel_assist.dto.response.AuthResponseDTO;
import com.svs.wheel_assist.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginDTO dto) {
        return ResponseEntity.ok(authService.login(dto));
    }


    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String, String>> forgotPassword(@Valid @RequestBody ForgotPasswordDTO dto) {
        authService.forgotPassword(dto);
        return ResponseEntity.ok(Map.of("message", "If that email is registered, you will receive a password reset OTP shortly."));
    }


    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, String>> resetPassword(@Valid @RequestBody ResetPasswordDTO dto) {
        authService.resetPassword(dto);
        return ResponseEntity.ok(Map.of("message", "Password has been reset successfully. Please log in with your new password."));
    }
}
