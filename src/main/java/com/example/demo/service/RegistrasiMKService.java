package com.example.demo.service;

import com.example.demo.dto.IpkResponse;
import com.example.demo.dto.RegistrasiMKDTO;
import com.example.demo.model.RegistrasiMK;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface RegistrasiMKService {
    RegistrasiMK registerMataKuliah(RegistrasiMKDTO registrasiMKDTO);
    RegistrasiMK getRegistrationById(Long id);
    Page<RegistrasiMK> getAllRegistrations(Pageable pageable);
    List<RegistrasiMK> getRegistrationsByMahasiswa(Long mahasiswaId);
    List<RegistrasiMK> getRegistrationsByKelas(Long kelasId);
    List<RegistrasiMK> getRegistrationsByDosen(Long dosenId);
    RegistrasiMK updateStatus(Long id, String status);
    RegistrasiMK updateNilai(Long id, String nilai);
    void cancelRegistration(Long id);

    IpkResponse calculateIpk(Long mahasiswaId);
    IpkResponse calculateIps(Long mahasiswaId, Integer semester);
}
