package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mata_kuliah_id", nullable = false)
    private MataKuliah mataKuliah;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dosen_id", nullable = false)
    private Dosen dosen;
}
