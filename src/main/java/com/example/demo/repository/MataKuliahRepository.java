package com.example.demo.repository;

import com.example.demo.model.MataKuliah;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MataKuliahRepository extends JpaRepository<MataKuliah, Long> {
    Optional<MataKuliah> findByKodeMk(String kodeMk);
    boolean existsByKodeMk(String kodeMk);

    @Query("SELECT DISTINCT mk FROM MataKuliah mk LEFT JOIN FETCH mk.prasyarat WHERE mk.id IN :ids")
    List<MataKuliah> findAllByIdIn(@Param("ids") List<Long> ids);
}
