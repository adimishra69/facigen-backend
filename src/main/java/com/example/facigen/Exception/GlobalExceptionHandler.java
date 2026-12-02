
package com.example.facigen.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handles OTP cooldown and daily request limits
    @ExceptionHandler(OtpLimitException.class)
    public ResponseEntity<Map<String, String>> handleOtpLimit(
            OtpLimitException ex
    ) {

        Map<String, String> body = new HashMap<>();

        body.put("code", ex.getCode());
        body.put("message", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.TOO_MANY_REQUESTS)
                .body(body);
    }

    // Handles other RuntimeExceptions
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(
            RuntimeException ex
    ) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ex.getMessage());
    }

    @ExceptionHandler(OtpVerificationException.class)
    public ResponseEntity<Map<String, String>> handleOtpVerification(
            OtpVerificationException ex
    ) {

        Map<String, String> body = new HashMap<>();

        body.put("code", ex.getCode());
        body.put("message", ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(body);
    }
}
