package com.example.demo.service;

import com.example.demo.dto.MahasiswaDTO;
import com.example.demo.model.Mahasiswa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface MahasiswaService {
    Mahasiswa createMahasiswa(MahasiswaDTO mahasiswaDTO);
    Mahasiswa getMahasiswaById(Long id);
    Mahasiswa getMahasiswaByNim(String nim);
    Page<Mahasiswa> getAllMahasiswa(Pageable pageable);
    Mahasiswa updateMahasiswa(Long id, MahasiswaDTO mahasiswaDTO);
    void deleteMahasiswa(Long id);
}
