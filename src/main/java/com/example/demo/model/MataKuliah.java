package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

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

    // Fitur 3: Prasyarat Mata Kuliah
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "mata_kuliah_prerequisite",
        joinColumns = @JoinColumn(name = "mata_kuliah_id"),
        inverseJoinColumns = @JoinColumn(name = "prerequisite_id")
    )
    @Builder.Default
    private List<MataKuliah> prasyarat = new ArrayList<>();
}

