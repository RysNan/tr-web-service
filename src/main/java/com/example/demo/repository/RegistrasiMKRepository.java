package com.example.demo.repository;

import com.example.demo.model.RegistrasiMK;
import org.springframework.data.jpa.repository.JpaRepository;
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
}
