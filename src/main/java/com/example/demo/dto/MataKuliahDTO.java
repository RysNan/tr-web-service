package com.example.demo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class MataKuliahDTO {

    @NotBlank(message = "Course code (Kode MK) is required")
    private String kodeMk;

    @NotBlank(message = "Course name (Nama MK) is required")
    private String namaMk;

    @NotNull(message = "Credits (SKS) is required")
    @Min(value = 1, message = "SKS must be at least 1")
    @Max(value = 6, message = "SKS cannot exceed 6")
    private Integer sks;

    // Fitur 3: Optional - set prasyarat saat create/update MK
    private List<Long> prasyaratIds;
}

