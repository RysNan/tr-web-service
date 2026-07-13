package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DosenDTO {

    @NotBlank(message = "NIDN is required")
    private String nidn;

    @NotBlank(message = "Name is required")
    private String nama;

    private String spesialisasi;

    private Long userId; // optional mapping to user login account
}
