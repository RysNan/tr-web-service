package com.example.demo.repository;

import com.example.demo.model.Hari;
import com.example.demo.model.RegistrasiMK;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RegistrasiMKRepository extends JpaRepository<RegistrasiMK, Long> {
    List<RegistrasiMK> findByMahasiswaId(Long mahasiswaId);
    List<RegistrasiMK> findByKelasId(Long kelasId);
    boolean existsByMahasiswaIdAndKelasId(Long mahasiswaId, Long kelasId);
    Optional<RegistrasiMK> findByMahasiswaIdAndKelasId(Long mahasiswaId, Long kelasId);
    List<RegistrasiMK> findByKelasDosenId(Long dosenId);

    long countByKelasId(Long kelasId);

    @Query("SELECT r FROM RegistrasiMK r JOIN FETCH r.kelas k JOIN FETCH k.mataKuliah WHERE r.mahasiswa.id = :mahasiswaId AND r.nilai IS NOT NULL")
    List<RegistrasiMK> findByMahasiswaIdAndNilaiIsNotNull(@Param("mahasiswaId") Long mahasiswaId);

    @Query("SELECT r FROM RegistrasiMK r JOIN FETCH r.kelas k WHERE r.mahasiswa.id = :mahasiswaId AND k.hari = :hari")
    List<RegistrasiMK> findByMahasiswaIdAndKelasHari(@Param("mahasiswaId") Long mahasiswaId, @Param("hari") Hari hari);

    @Query("SELECT r FROM RegistrasiMK r JOIN FETCH r.kelas k JOIN FETCH k.mataKuliah WHERE r.mahasiswa.id = :mahasiswaId AND r.nilai IS NOT NULL AND k.semester = :semester")
    List<RegistrasiMK> findByMahasiswaIdAndNilaiIsNotNullAndKelasSemester(@Param("mahasiswaId") Long mahasiswaId, @Param("semester") Integer semester);

    Page<RegistrasiMK> findAll(Pageable pageable);
}
