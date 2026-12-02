
package com.example.facigen.Exception;

public class OtpVerificationException extends RuntimeException {

    private final String code;

    public OtpVerificationException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
