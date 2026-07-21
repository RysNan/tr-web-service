package com.example.demo.service;

import com.example.demo.dto.MataKuliahDTO;
import com.example.demo.model.MataKuliah;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface MataKuliahService {
    MataKuliah createMataKuliah(MataKuliahDTO mataKuliahDTO);
    MataKuliah getMataKuliahById(Long id);
    MataKuliah getMataKuliahByKode(String kodeMk);
    Page<MataKuliah> getAllMataKuliah(Pageable pageable);
    MataKuliah updateMataKuliah(Long id, MataKuliahDTO mataKuliahDTO);
    void deleteMataKuliah(Long id);
    MataKuliah setPrerequisites(Long mataKuliahId, List<Long> prasyaratIds);
}
