package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

@Entity
@Table(name = "kelas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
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
    private Integer kapasitas;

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
    @ToString.Exclude
    private MataKuliah mataKuliah;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dosen_id", nullable = false)
    @ToString.Exclude
    private Dosen dosen;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Kelas kelas = (Kelas) o;
        return id != null && Objects.equals(id, kelas.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
