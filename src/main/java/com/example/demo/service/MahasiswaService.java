package com.example.demo.service;

import com.example.demo.dto.MahasiswaDTO;
import com.example.demo.model.Mahasiswa;
import java.util.List;

public interface MahasiswaService {
    Mahasiswa createMahasiswa(MahasiswaDTO mahasiswaDTO);
    Mahasiswa getMahasiswaById(Long id);
    Mahasiswa getMahasiswaByNim(String nim);
    List<Mahasiswa> getAllMahasiswa();
    Mahasiswa updateMahasiswa(Long id, MahasiswaDTO mahasiswaDTO);
    void deleteMahasiswa(Long id);
}
