package com.example.demo.service;

import com.example.demo.dto.DosenDTO;
import com.example.demo.model.Dosen;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface DosenService {
    Dosen createDosen(DosenDTO dosenDTO);
    Dosen getDosenById(Long id);
    Dosen getDosenByNidn(String nidn);
    Page<Dosen> getAllDosen(Pageable pageable);
    Dosen updateDosen(Long id, DosenDTO dosenDTO);
    void deleteDosen(Long id);
}
