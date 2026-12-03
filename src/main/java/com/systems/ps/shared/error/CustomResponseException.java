package com.systems.ps.shared.error;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomResponseException extends RuntimeException {
    private int code;
    private String message;

    public CustomResponseException(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public static CustomResponseException ResourceNotFound(String message) {
        return new CustomResponseException(404, message);
    }


    public static CustomResponseException badRequest(String message) {
        return new CustomResponseException(400, message);
    }

    public static CustomResponseException BadCredentials() {
        return new CustomResponseException(401, "Bad Credential");
    }


}