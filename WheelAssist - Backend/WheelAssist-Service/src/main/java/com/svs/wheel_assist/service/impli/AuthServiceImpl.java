package com.svs.wheel_assist.service.impli;

import com.svs.wheel_assist.dto.request.ForgotPasswordDTO;
import com.svs.wheel_assist.dto.request.LoginDTO;
import com.svs.wheel_assist.dto.request.ResetPasswordDTO;
import com.svs.wheel_assist.dto.response.AuthResponseDTO;
import com.svs.wheel_assist.entity.Mechanic;
import com.svs.wheel_assist.entity.PasswordResetToken;
import com.svs.wheel_assist.entity.User;
import com.svs.wheel_assist.enums.Role;
import com.svs.wheel_assist.repo.MechanicRepository;
import com.svs.wheel_assist.repo.PasswordResetTokenRepository;
import com.svs.wheel_assist.repo.UserRepository;
import com.svs.wheel_assist.security.JwtService;
import com.svs.wheel_assist.service.AuthService;
import com.svs.wheel_assist.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final MechanicRepository mechanicRepository;
    private final JwtService jwtService;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Override
    public AuthResponseDTO login(LoginDTO dto) {

        // Delegates the actual password check to Spring Security's
        // AuthenticationManager, which uses the DaoAuthenticationProvider
        // (CustomUserDetailsService + BCryptPasswordEncoder) configured
        // in SecurityConfig. Throws BadCredentialsException on mismatch.
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        String token = jwtService.generateToken(user);

        Long mechanicId = null;
        if (user.getRole() == Role.MECHANIC) {
            Mechanic mechanic = mechanicRepository.findByUserUserId(user.getUserId()).orElse(null);
            if (mechanic != null) {
                mechanicId = mechanic.getMechanicId();
            }
        }

        return AuthResponseDTO.builder()
                .token(token)
                .userId(user.getUserId())
                .name(user.getName())
                .role(user.getRole())
                .mechanicId(mechanicId)
                .build();
    }

    @Override
    @Transactional
    public void forgotPassword(ForgotPasswordDTO dto) {
        // Silently do nothing if email not found — avoids user enumeration
        User user = userRepository.findByEmail(dto.getEmail()).orElse(null);
        if (user == null) {
            return;
        }

        // Invalidate any existing unused tokens for this user
        passwordResetTokenRepository.deleteByUser(user);

        // Generate a random 6-digit OTP
        String otp = String.format("%06d", new Random().nextInt(1_000_000));

        PasswordResetToken resetToken = PasswordResetToken.builder()
                .token(otp)
                .user(user)
                .expiresAt(LocalDateTime.now().plusMinutes(15))
                .used(false)
                .build();

        passwordResetTokenRepository.save(resetToken);

        // Send email asynchronously (won't block the HTTP response)
        emailService.sendPasswordResetEmail(user.getEmail(), user.getName(), otp);
    }

    @Override
    @Transactional
    public void resetPassword(ResetPasswordDTO dto) {
        PasswordResetToken resetToken = passwordResetTokenRepository
                .findByTokenAndUsedFalse(dto.getToken())
                .orElseThrow(() -> new IllegalArgumentException("Invalid or already used OTP."));

        if (resetToken.isExpired()) {
            throw new IllegalArgumentException("OTP has expired. Please request a new one.");
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);

        // Mark token as used so it can't be replayed
        resetToken.setUsed(true);
        passwordResetTokenRepository.save(resetToken);
    }
}
