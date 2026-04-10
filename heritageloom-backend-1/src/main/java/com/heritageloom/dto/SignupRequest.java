package com.heritageloom.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String name;
    private String email;
    private String password;
    // Buyer, Artisan, Admin, Marketing Specialist
    private String role;
}
