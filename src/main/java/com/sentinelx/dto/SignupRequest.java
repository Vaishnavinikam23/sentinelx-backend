package com.sentinelx.dto;

import com.sentinelx.security.Role;
import lombok.Data;

@Data
public class SignupRequest {

    private String username;
    private String password;
    private Role role;
}