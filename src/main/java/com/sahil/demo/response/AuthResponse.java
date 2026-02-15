package com.sahil.demo.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AuthResponse {
    private String jwt;
    private String message;


    public AuthResponse(String token, String signUpSuccess) {
        this.jwt = token;
        this.message = signUpSuccess;
    }
}
