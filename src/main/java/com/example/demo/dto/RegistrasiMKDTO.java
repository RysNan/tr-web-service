package com.example.demo.dto;

import com.example.demo.model.Grade;
import com.example.demo.model.StatusPendaftaran;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegistrasiMKDTO {

    @NotNull(message = "Mahasiswa ID is required")
    private Long mahasiswaId;

    @NotNull(message = "Kelas ID is required")
    private Long kelasId;

    private StatusPendaftaran status;

    private Grade nilai;
}
