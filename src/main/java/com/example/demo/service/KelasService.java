package com.example.demo.service;

import com.example.demo.dto.KelasDTO;
import com.example.demo.model.Kelas;
import java.util.List;

public interface KelasService {
    Kelas createKelas(KelasDTO kelasDTO);
    Kelas getKelasById(Long id);
    List<Kelas> getAllKelas();
    List<Kelas> getKelasByDosen(Long dosenId);
    List<Kelas> getKelasByMataKuliah(Long mataKuliahId);
    List<Kelas> getKelasByTahunAjaran(String tahunAjaran);
    Kelas updateKelas(Long id, KelasDTO kelasDTO);
    void deleteKelas(Long id);
}
