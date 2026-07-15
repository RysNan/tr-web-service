package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalTime;

@Entity
@Table(name = "kelas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Kelas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nama_kelas", nullable = false)
    private String namaKelas;

    @Column(nullable = false)
    private Integer semester;

    @Column(name = "tahun_ajaran", nullable = false)
    private String tahunAjaran;

    @Column(nullable = false)
    private Integer kapasitas; // Fitur 2: Kuota maksimum mahasiswa

    // Fitur 4: Jadwal & Ruangan (nullable - jadwal bisa diisi belakangan)
    @Enumerated(EnumType.STRING)
    @Column
    private Hari hari;

    @Column(name = "jam_mulai")
    private LocalTime jamMulai;

    @Column(name = "jam_selesai")
    private LocalTime jamSelesai;

    @Column
    private String ruangan;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mata_kuliah_id", nullable = false)
    private MataKuliah mataKuliah;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dosen_id", nullable = false)
    private Dosen dosen;
}
