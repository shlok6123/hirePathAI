package com.Hire.Path.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        // 1. Username Validation
        @NotBlank(message = "Username is required")
        String username,

        // 2. Email Validation
        @Email(message = "Invalid email format")
        @NotBlank(message = "Email is required")
        String email,

        // 3. Password Validation (Min 6, Max 100)
        @Size(min = 6, max = 100, message = "Password must be between 6 and 100 characters")
        @NotBlank
        String password
) {

}
