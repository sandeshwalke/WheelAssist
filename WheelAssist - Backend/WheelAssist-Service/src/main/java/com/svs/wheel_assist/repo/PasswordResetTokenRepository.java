package com.svs.wheel_assist.repo;

import com.svs.wheel_assist.entity.PasswordResetToken;
import com.svs.wheel_assist.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {

    Optional<PasswordResetToken> findByTokenAndUsedFalse(String token);

    void deleteByUser(User user);
}
