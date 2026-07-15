package com.example.demo.service.impl;

import com.example.demo.dto.KelasDTO;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Dosen;
import com.example.demo.model.Kelas;
import com.example.demo.model.MataKuliah;
import com.example.demo.repository.DosenRepository;
import com.example.demo.repository.KelasRepository;
import com.example.demo.repository.MataKuliahRepository;
import com.example.demo.service.KelasService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KelasServiceImpl implements KelasService {

    private final KelasRepository kelasRepository;
    private final MataKuliahRepository mataKuliahRepository;
    private final DosenRepository dosenRepository;

    @Override
    public Kelas createKelas(KelasDTO kelasDTO) {
        MataKuliah mataKuliah = mataKuliahRepository.findById(kelasDTO.getMataKuliahId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + kelasDTO.getMataKuliahId()));

        Dosen dosen = dosenRepository.findById(kelasDTO.getDosenId())
                .orElseThrow(() -> new ResourceNotFoundException("Lecturer not found with id: " + kelasDTO.getDosenId()));

        Kelas kelas = Kelas.builder()
                .namaKelas(kelasDTO.getNamaKelas())
                .semester(kelasDTO.getSemester())
                .tahunAjaran(kelasDTO.getTahunAjaran())
                .kapasitas(kelasDTO.getKapasitas())
                .hari(kelasDTO.getHari())
                .jamMulai(kelasDTO.getJamMulai())
                .jamSelesai(kelasDTO.getJamSelesai())
                .ruangan(kelasDTO.getRuangan())
                .mataKuliah(mataKuliah)
                .dosen(dosen)
                .build();

        return kelasRepository.save(kelas);
    }

    @Override
    public Kelas getKelasById(Long id) {
        return kelasRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Class not found with id: " + id));
    }

    @Override
    public List<Kelas> getAllKelas() {
        return kelasRepository.findAll();
    }

    @Override
    public List<Kelas> getKelasByDosen(Long dosenId) {
        return kelasRepository.findByDosenId(dosenId);
    }

    @Override
    public List<Kelas> getKelasByMataKuliah(Long mataKuliahId) {
        return kelasRepository.findByMataKuliahId(mataKuliahId);
    }

    @Override
    public List<Kelas> getKelasByTahunAjaran(String tahunAjaran) {
        return kelasRepository.findByTahunAjaran(tahunAjaran);
    }

    @Override
    public Kelas updateKelas(Long id, KelasDTO kelasDTO) {
        Kelas kelas = getKelasById(id);

        MataKuliah mataKuliah = mataKuliahRepository.findById(kelasDTO.getMataKuliahId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + kelasDTO.getMataKuliahId()));

        Dosen dosen = dosenRepository.findById(kelasDTO.getDosenId())
                .orElseThrow(() -> new ResourceNotFoundException("Lecturer not found with id: " + kelasDTO.getDosenId()));

        kelas.setNamaKelas(kelasDTO.getNamaKelas());
        kelas.setSemester(kelasDTO.getSemester());
        kelas.setTahunAjaran(kelasDTO.getTahunAjaran());
        kelas.setKapasitas(kelasDTO.getKapasitas());
        kelas.setHari(kelasDTO.getHari());
        kelas.setJamMulai(kelasDTO.getJamMulai());
        kelas.setJamSelesai(kelasDTO.getJamSelesai());
        kelas.setRuangan(kelasDTO.getRuangan());
        kelas.setMataKuliah(mataKuliah);
        kelas.setDosen(dosen);

        return kelasRepository.save(kelas);
    }

    @Override
    public void deleteKelas(Long id) {
        Kelas kelas = getKelasById(id);
        kelasRepository.delete(kelas);
    }
}
