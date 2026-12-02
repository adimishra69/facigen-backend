
package com.example.facigen.Service;

import com.example.facigen.Entity.OtpRateLimit;
import com.example.facigen.Repository.OtpRateLimitRepository;
import com.example.facigen.Exception.OtpLimitException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Locale;

@Service
public class OtpRateLimitService {

    private final OtpRateLimitRepository repository;

    public OtpRateLimitService(OtpRateLimitRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void checkAndRecordRequest(String email) {

        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);

        LocalDateTime now = LocalDateTime.now();

        OtpRateLimit limit = repository.findByEmail(normalizedEmail)
                .orElse(null);

        // First OTP request for this email
        if (limit == null) {

            limit = new OtpRateLimit();
            limit.setEmail(normalizedEmail);
            limit.setRequestCount(1);
            limit.setWindowStartedAt(now);
            limit.setLastOtpSentAt(now);

            repository.save(limit);
            return;
        }

        // Reset after 24 hours
        if (!now.isBefore(limit.getWindowStartedAt().plusHours(24))) {

            limit.setRequestCount(1);
            limit.setWindowStartedAt(now);
            limit.setLastOtpSentAt(now);

            repository.save(limit);
            return;
        }

        // 30-second cooldown
        if (now.isBefore(limit.getLastOtpSentAt().plusSeconds(30))) {

            throw new RuntimeException(
                    "Please wait 30 seconds before requesting another OTP."
            );
        }

        // Maximum 5 requests per 24 hours
        if (limit.getRequestCount() >= 5) {

            throw new OtpLimitException(
                    "OTP_DAILY_LIMIT_REACHED",
                    "Daily OTP limit reached. Please try again after 24 hours."
            );
        }

        // Record this OTP request
        limit.setRequestCount(limit.getRequestCount() + 1);
        limit.setLastOtpSentAt(now);

        repository.save(limit);
    }
}