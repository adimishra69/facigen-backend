
package com.example.facigen.Repository;

import com.example.facigen.Entity.OtpRateLimit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface OtpRateLimitRepository
        extends JpaRepository<OtpRateLimit, Long> {

    Optional<OtpRateLimit> findByEmail(String email);
    void deleteByLastOtpSentAtBefore(LocalDateTime dateTime);
}
