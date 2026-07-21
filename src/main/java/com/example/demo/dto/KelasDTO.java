package com.example.demo.dto;

import com.example.demo.model.Hari;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import java.time.LocalTime;

@Data
public class KelasDTO {

    @NotBlank(message = "Class name is required")
    private String namaKelas;

    @NotNull(message = "Semester is required")
    @Min(value = 1, message = "Semester must be 1 or higher")
    private Integer semester;

    @NotBlank(message = "Academic year (Tahun Ajaran) is required")
    @Pattern(regexp = "\\d{4}/\\d{4}", message = "Format: YYYY/YYYY (e.g. 2024/2025)")
    private String tahunAjaran;

    @NotNull(message = "Capacity (Kapasitas) is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer kapasitas; // Fitur 2: Kuota kelas

    @NotNull(message = "Course ID (Mata Kuliah ID) is required")
    private Long mataKuliahId;

    @NotNull(message = "Lecturer ID (Dosen ID) is required")
    private Long dosenId;

    // Fitur 4: Jadwal & Ruangan (opsional, bisa null)
    private Hari hari;
    private LocalTime jamMulai;
    private LocalTime jamSelesai;
    private String ruangan;
}

