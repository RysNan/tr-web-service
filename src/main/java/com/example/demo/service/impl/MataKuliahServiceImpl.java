package com.example.demo.service.impl;

import com.example.demo.dto.MataKuliahDTO;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.MataKuliah;
import com.example.demo.repository.MataKuliahRepository;
import com.example.demo.service.MataKuliahService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

        if (mataKuliahDTO.getPrasyaratIds() != null && !mataKuliahDTO.getPrasyaratIds().isEmpty()) {
            List<MataKuliah> prasyaratList = resolvePrasyarat(mataKuliahDTO.getPrasyaratIds());
            validateNoSelfReference(mataKuliahDTO.getKodeMk(), mataKuliahDTO.getPrasyaratIds());
            validateNoCycles(mataKuliahDTO.getPrasyaratIds());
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
    public Page<MataKuliah> getAllMataKuliah(Pageable pageable) {
        return mataKuliahRepository.findAll(pageable);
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

        if (mataKuliahDTO.getPrasyaratIds() != null) {
            List<MataKuliah> prasyaratList = resolvePrasyarat(mataKuliahDTO.getPrasyaratIds());
            validateNoSelfReference(mataKuliahDTO.getKodeMk(), mataKuliahDTO.getPrasyaratIds());
            validateNoCycles(mataKuliahDTO.getPrasyaratIds());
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

        validateNoSelfReferenceById(mataKuliahId, prasyaratIds);
        validateNoCyclesById(mataKuliahId, prasyaratIds);

        List<MataKuliah> prasyaratList = prasyaratIds.isEmpty()
                ? new ArrayList<>()
                : resolvePrasyarat(prasyaratIds);

        mataKuliah.setPrasyarat(prasyaratList);
        return mataKuliahRepository.save(mataKuliah);
    }

    private List<MataKuliah> resolvePrasyarat(List<Long> ids) {
        List<MataKuliah> found = mataKuliahRepository.findAllByIdIn(ids);
        if (found.size() != ids.size()) {
            Set<Long> foundIds = new HashSet<>();
            for (MataKuliah mk : found) {
                foundIds.add(mk.getId());
            }
            List<Long> missing = new ArrayList<>();
            for (Long id : ids) {
                if (!foundIds.contains(id)) {
                    missing.add(id);
                }
            }
            throw new BadRequestException("Prerequisite courses not found with ids: " + missing);
        }
        return found;
    }

    private void validateNoSelfReference(String kodeMk, List<Long> prasyaratIds) {
        for (Long id : prasyaratIds) {
            MataKuliah mk = getMataKuliahById(id);
            if (mk.getKodeMk().equals(kodeMk)) {
                throw new BadRequestException("A course cannot be its own prerequisite");
            }
        }
    }

    private void validateNoSelfReferenceById(Long mataKuliahId, List<Long> prasyaratIds) {
        if (prasyaratIds.contains(mataKuliahId)) {
            throw new BadRequestException("A course cannot be its own prerequisite");
        }
    }

    private void validateNoCycles(List<Long> prasyaratIds) {
        for (Long id : prasyaratIds) {
            if (hasCycle(id, new HashSet<>())) {
                throw new BadRequestException("Setting these prerequisites would create a circular dependency");
            }
        }
    }

    private void validateNoCyclesById(Long mataKuliahId, List<Long> prasyaratIds) {
        for (Long id : prasyaratIds) {
            Set<Long> visited = new HashSet<>();
            visited.add(mataKuliahId);
            if (hasCycleFrom(id, visited)) {
                throw new BadRequestException("Setting these prerequisites would create a circular dependency");
            }
        }
    }

    private boolean hasCycle(Long course_id, Set<Long> visited) {
        if (visited.contains(course_id)) return true;
        visited.add(course_id);
        MataKuliah mk = getMataKuliahById(course_id);
        if (mk.getPrasyarat() != null) {
            for (MataKuliah prereq : mk.getPrasyarat()) {
                if (hasCycle(prereq.getId(), new HashSet<>(visited))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasCycleFrom(Long courseId, Set<Long> visited) {
        if (visited.contains(courseId)) return true;
        visited.add(courseId);
        MataKuliah mk = getMataKuliahById(courseId);
        if (mk.getPrasyarat() != null) {
            for (MataKuliah prereq : mk.getPrasyarat()) {
                if (hasCycleFrom(prereq.getId(), new HashSet<>(visited))) {
                    return true;
                }
            }
        }
        return false;
    }
}
