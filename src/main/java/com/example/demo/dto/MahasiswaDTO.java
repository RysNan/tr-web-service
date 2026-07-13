package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MahasiswaDTO {

    @NotBlank(message = "NIM is required")
    private String nim;

    @NotBlank(message = "Name is required")
    private String nama;

    @NotBlank(message = "Department (Jurusan) is required")
    private String jurusan;

    @NotNull(message = "Intake Year (Angkatan) is required")
    @Min(value = 2000, message = "Intake Year must be 2000 or later")
    private Integer angkatan;

    private Long userId; // optional mapping to user login account
}
