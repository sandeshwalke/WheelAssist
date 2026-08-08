package com.svs.wheel_assist.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "password_reset_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PasswordResetToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The secure random 6-digit OTP sent to the user's email.
     */
    @Column(nullable = false, length = 10)
    private String token;

    /**
     * The user this reset token belongs to.
     */
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /**
     * When this token expires (15 minutes from creation).
     */
    @Column(nullable = false)
    private LocalDateTime expiresAt;

    /**
     * Whether this token has already been used.
     */
    @Column(nullable = false)
    private boolean used = false;

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }
}
