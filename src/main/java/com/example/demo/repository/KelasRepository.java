package com.example.demo.repository;

import com.example.demo.model.Hari;
import com.example.demo.model.Kelas;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KelasRepository extends JpaRepository<Kelas, Long> {
    List<Kelas> findByDosenId(Long dosenId);
    List<Kelas> findByMataKuliahId(Long mataKuliahId);
    List<Kelas> findByTahunAjaran(String tahunAjaran);

    List<Kelas> findByDosenIdAndHari(Long dosenId, Hari hari);

    @Query("SELECT k FROM Kelas k WHERE k.ruangan = :ruangan AND k.hari = :hari")
    List<Kelas> findByRuanganAndHari(@Param("ruangan") String ruangan, @Param("hari") Hari hari);

    Page<Kelas> findAll(Pageable pageable);
}
