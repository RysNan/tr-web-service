package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "NIM is required")
    private String nim;

    @NotBlank(message = "Name is required")
    private String nama;

    @NotBlank(message = "Department is required")
    private String jurusan;

    @NotNull(message = "Intake year is required")
    @Min(value = 2000, message = "Intake year must be 2000 or later")
    private Integer angkatan;
}
