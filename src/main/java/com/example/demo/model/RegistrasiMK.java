package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "registrasi_mk", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"mahasiswa_id", "kelas_id"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrasiMK {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mahasiswa_id", nullable = false)
    private Mahasiswa mahasiswa;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "kelas_id", nullable = false)
    private Kelas kelas;

    @Column(name = "tanggal_registrasi", nullable = false)
    private LocalDate tanggalRegistrasi;

    @Column(nullable = false)
    private String status; // PENDING, APPROVED, REJECTED

    private String nilai; // A, B, C, D, E, etc.
}
