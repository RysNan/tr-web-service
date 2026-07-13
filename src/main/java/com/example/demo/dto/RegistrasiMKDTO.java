package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegistrasiMKDTO {

    @NotNull(message = "Mahasiswa ID is required")
    private Long mahasiswaId;

    @NotNull(message = "Kelas ID is required")
    private Long kelasId;

    private String status; // defaults to PENDING in service if null

    private String nilai; // optional, used when updating grade
}
