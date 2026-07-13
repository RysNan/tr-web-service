package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class KelasDTO {

    @NotBlank(message = "Class name is required")
    private String namaKelas;

    @NotNull(message = "Semester is required")
    @Min(value = 1, message = "Semester must be 1 or higher")
    private Integer semester;

    @NotBlank(message = "Academic year (Tahun Ajaran) is required")
    private String tahunAjaran;

    @NotNull(message = "Course ID (Mata Kuliah ID) is required")
    private Long mataKuliahId;

    @NotNull(message = "Lecturer ID (Dosen ID) is required")
    private Long dosenId;
}
