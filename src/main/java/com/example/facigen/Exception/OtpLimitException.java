package com.example.facigen.Exception;

import lombok.Data;


public class OtpLimitException extends RuntimeException {

    private final String code;

    public OtpLimitException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}