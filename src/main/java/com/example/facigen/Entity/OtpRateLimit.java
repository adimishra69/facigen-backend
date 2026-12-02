
package com.example.facigen.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name = "otp_rate_limits",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "email")
        }
)
public class OtpRateLimit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    // Maximum 5 OTP requests in 24 hours
    @Column(nullable = false)
    private int requestCount = 0;

    // Start of the 24-hour limit window
    @Column(nullable = false)
    private LocalDateTime windowStartedAt;

    // Last OTP request time (30-second cooldown)
    @Column(nullable = false)
    private LocalDateTime lastOtpSentAt;
}
