package com.example.demo.service.impl;

import com.example.demo.dto.RegistrasiMKDTO;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Kelas;
import com.example.demo.model.Mahasiswa;
import com.example.demo.model.RegistrasiMK;
import com.example.demo.repository.KelasRepository;
import com.example.demo.repository.MahasiswaRepository;
import com.example.demo.repository.RegistrasiMKRepository;
import com.example.demo.service.RegistrasiMKService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistrasiMKServiceImpl implements RegistrasiMKService {

    private final RegistrasiMKRepository registrasiMKRepository;
    private final MahasiswaRepository mahasiswaRepository;
    private final KelasRepository kelasRepository;

    @Override
    public RegistrasiMK registerMataKuliah(RegistrasiMKDTO registrasiMKDTO) {
        Mahasiswa mahasiswa = mahasiswaRepository.findById(registrasiMKDTO.getMahasiswaId())
                .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa not found with id: " + registrasiMKDTO.getMahasiswaId()));

        Kelas kelas = kelasRepository.findById(registrasiMKDTO.getKelasId())
                .orElseThrow(() -> new ResourceNotFoundException("Class not found with id: " + registrasiMKDTO.getKelasId()));

        if (registrasiMKRepository.existsByMahasiswaIdAndKelasId(registrasiMKDTO.getMahasiswaId(), registrasiMKDTO.getKelasId())) {
            throw new BadRequestException("Mahasiswa is already registered in this class");
        }

        String status = registrasiMKDTO.getStatus() != null ? registrasiMKDTO.getStatus() : "PENDING";

        RegistrasiMK registration = RegistrasiMK.builder()
                .mahasiswa(mahasiswa)
                .kelas(kelas)
                .tanggalRegistrasi(LocalDate.now())
                .status(status)
                .nilai(registrasiMKDTO.getNilai())
                .build();

        return registrasiMKRepository.save(registration);
    }

    @Override
    public RegistrasiMK getRegistrationById(Long id) {
        return registrasiMKRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registration not found with id: " + id));
    }

    @Override
    public List<RegistrasiMK> getAllRegistrations() {
        return registrasiMKRepository.findAll();
    }

    @Override
    public List<RegistrasiMK> getRegistrationsByMahasiswa(Long mahasiswaId) {
        if (!mahasiswaRepository.existsById(mahasiswaId)) {
            throw new ResourceNotFoundException("Mahasiswa not found with id: " + mahasiswaId);
        }
        return registrasiMKRepository.findByMahasiswaId(mahasiswaId);
    }

    @Override
    public List<RegistrasiMK> getRegistrationsByKelas(Long kelasId) {
        if (!kelasRepository.existsById(kelasId)) {
            throw new ResourceNotFoundException("Class not found with id: " + kelasId);
        }
        return registrasiMKRepository.findByKelasId(kelasId);
    }

    @Override
    public List<RegistrasiMK> getRegistrationsByDosen(Long dosenId) {
        return registrasiMKRepository.findByKelasDosenId(dosenId);
    }

    @Override
    public RegistrasiMK updateStatus(Long id, String status) {
        RegistrasiMK registration = getRegistrationById(id);
        registration.setStatus(status.toUpperCase());
        return registrasiMKRepository.save(registration);
    }

    @Override
    public RegistrasiMK updateNilai(Long id, String nilai) {
        RegistrasiMK registration = getRegistrationById(id);
        registration.setNilai(nilai.toUpperCase());
        return registrasiMKRepository.save(registration);
    }

    @Override
    public void cancelRegistration(Long id) {
        RegistrasiMK registration = getRegistrationById(id);
        registrasiMKRepository.delete(registration);
    }
}
