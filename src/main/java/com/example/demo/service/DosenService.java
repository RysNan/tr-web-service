package com.example.demo.service;

import com.example.demo.dto.DosenDTO;
import com.example.demo.model.Dosen;
import java.util.List;

public interface DosenService {
    Dosen createDosen(DosenDTO dosenDTO);
    Dosen getDosenById(Long id);
    Dosen getDosenByNidn(String nidn);
    List<Dosen> getAllDosen();
    Dosen updateDosen(Long id, DosenDTO dosenDTO);
    void deleteDosen(Long id);
}
