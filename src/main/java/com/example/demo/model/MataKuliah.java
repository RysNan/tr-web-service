package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mata_kuliah")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MataKuliah {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kode_mk", nullable = false, unique = true)
    private String kodeMk;

    @Column(name = "nama_mk", nullable = false)
    private String namaMk;

    @Column(nullable = false)
    private Integer sks;
}
