package com.example.demo.service.impl;

import com.example.demo.dto.MataKuliahDTO;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.MataKuliah;
import com.example.demo.repository.MataKuliahRepository;
import com.example.demo.service.MataKuliahService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MataKuliahServiceImpl implements MataKuliahService {

    private final MataKuliahRepository mataKuliahRepository;

    @Override
    public MataKuliah createMataKuliah(MataKuliahDTO mataKuliahDTO) {
        if (mataKuliahRepository.existsByKodeMk(mataKuliahDTO.getKodeMk())) {
            throw new BadRequestException("Course code " + mataKuliahDTO.getKodeMk() + " already exists");
        }

        MataKuliah mataKuliah = MataKuliah.builder()
                .kodeMk(mataKuliahDTO.getKodeMk())
                .namaMk(mataKuliahDTO.getNamaMk())
                .sks(mataKuliahDTO.getSks())
                .build();

        // Opsional: set prasyarat saat create
        if (mataKuliahDTO.getPrasyaratIds() != null && !mataKuliahDTO.getPrasyaratIds().isEmpty()) {
            List<MataKuliah> prasyaratList = mataKuliahRepository.findAllByIdIn(mataKuliahDTO.getPrasyaratIds());
            mataKuliah.setPrasyarat(prasyaratList);
        }

        return mataKuliahRepository.save(mataKuliah);
    }

    @Override
    public MataKuliah getMataKuliahById(Long id) {
        return mataKuliahRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    @Override
    public MataKuliah getMataKuliahByKode(String kodeMk) {
        return mataKuliahRepository.findByKodeMk(kodeMk)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with code: " + kodeMk));
    }

    @Override
    public List<MataKuliah> getAllMataKuliah() {
        return mataKuliahRepository.findAll();
    }

    @Override
    public MataKuliah updateMataKuliah(Long id, MataKuliahDTO mataKuliahDTO) {
        MataKuliah mataKuliah = getMataKuliahById(id);

        if (!mataKuliah.getKodeMk().equals(mataKuliahDTO.getKodeMk()) && mataKuliahRepository.existsByKodeMk(mataKuliahDTO.getKodeMk())) {
            throw new BadRequestException("Course code " + mataKuliahDTO.getKodeMk() + " already exists");
        }

        mataKuliah.setKodeMk(mataKuliahDTO.getKodeMk());
        mataKuliah.setNamaMk(mataKuliahDTO.getNamaMk());
        mataKuliah.setSks(mataKuliahDTO.getSks());

        // Opsional: update prasyarat saat update MK
        if (mataKuliahDTO.getPrasyaratIds() != null) {
            List<MataKuliah> prasyaratList = mataKuliahRepository.findAllByIdIn(mataKuliahDTO.getPrasyaratIds());
            mataKuliah.setPrasyarat(prasyaratList);
        }

        return mataKuliahRepository.save(mataKuliah);
    }

    @Override
    public void deleteMataKuliah(Long id) {
        MataKuliah mataKuliah = getMataKuliahById(id);
        mataKuliahRepository.delete(mataKuliah);
    }

    @Override
    @Transactional
    public MataKuliah setPrerequisites(Long mataKuliahId, List<Long> prasyaratIds) {
        MataKuliah mataKuliah = getMataKuliahById(mataKuliahId);

        // Validasi: MK tidak boleh menjadi prasyarat dirinya sendiri
        if (prasyaratIds.contains(mataKuliahId)) {
            throw new BadRequestException("A course cannot be its own prerequisite");
        }

        List<MataKuliah> prasyaratList = prasyaratIds.isEmpty()
                ? new ArrayList<>()
                : mataKuliahRepository.findAllByIdIn(prasyaratIds);


        mataKuliah.setPrasyarat(prasyaratList);
        return mataKuliahRepository.save(mataKuliah);
    }
}
