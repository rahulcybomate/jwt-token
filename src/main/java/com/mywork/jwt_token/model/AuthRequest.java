package com.mywork.jwt_token.model;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
