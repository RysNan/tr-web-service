package com.example.demo.repository;

import com.example.demo.model.MataKuliah;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MataKuliahRepository extends JpaRepository<MataKuliah, Long> {
    Optional<MataKuliah> findByKodeMk(String kodeMk);
    boolean existsByKodeMk(String kodeMk);
}
