package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IpkResponse {

    private Long mahasiswaId;
    private String nama;
    private String nim;
    private double ipk;        // IPK kumulatif (semua semester)
    private int totalSksLulus; // Total SKS yang sudah lulus (bukan nilai E)

    // Detail per semester (untuk IPS)
    private List<SemesterDetail> rincianPerSemester;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SemesterDetail {
        private int semester;
        private double ips;          // IPS semester ini
        private int sksAmbil;        // Total SKS yang diambil semester ini
        private int sksLulus;        // Total SKS yang lulus semester ini
        private List<MataKuliahNilai> mataKuliah;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MataKuliahNilai {
        private String kodeMk;
        private String namaMk;
        private int sks;
        private String nilai;
        private double bobotNilai;
    }
}
