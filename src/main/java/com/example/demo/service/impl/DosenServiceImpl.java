package com.example.demo.service.impl;

import com.example.demo.dto.DosenDTO;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Dosen;
import com.example.demo.model.User;
import com.example.demo.repository.DosenRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.DosenService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DosenServiceImpl implements DosenService {

    private final DosenRepository dosenRepository;
    private final UserRepository userRepository;

    @Override
    public Dosen createDosen(DosenDTO dosenDTO) {
        if (dosenRepository.existsByNidn(dosenDTO.getNidn())) {
            throw new BadRequestException("NIDN " + dosenDTO.getNidn() + " already exists");
        }

        User user = null;
        if (dosenDTO.getUserId() != null) {
            user = userRepository.findById(dosenDTO.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + dosenDTO.getUserId()));
        }

        Dosen dosen = Dosen.builder()
                .nidn(dosenDTO.getNidn())
                .nama(dosenDTO.getNama())
                .spesialisasi(dosenDTO.getSpesialisasi())
                .user(user)
                .build();

        return dosenRepository.save(dosen);
    }

    @Override
    public Dosen getDosenById(Long id) {
        return dosenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dosen not found with id: " + id));
    }

    @Override
    public Dosen getDosenByNidn(String nidn) {
        return dosenRepository.findByNidn(nidn)
                .orElseThrow(() -> new ResourceNotFoundException("Dosen not found with NIDN: " + nidn));
    }

    @Override
    public Page<Dosen> getAllDosen(Pageable pageable) {
        return dosenRepository.findAll(pageable);
    }

    @Override
    public Dosen updateDosen(Long id, DosenDTO dosenDTO) {
        Dosen dosen = getDosenById(id);

        if (!dosen.getNidn().equals(dosenDTO.getNidn()) && dosenRepository.existsByNidn(dosenDTO.getNidn())) {
            throw new BadRequestException("NIDN " + dosenDTO.getNidn() + " already exists");
        }

        dosen.setNidn(dosenDTO.getNidn());
        dosen.setNama(dosenDTO.getNama());
        dosen.setSpesialisasi(dosenDTO.getSpesialisasi());

        if (dosenDTO.getUserId() != null) {
            User user = userRepository.findById(dosenDTO.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + dosenDTO.getUserId()));
            dosen.setUser(user);
        }

        return dosenRepository.save(dosen);
    }

    @Override
    public void deleteDosen(Long id) {
        Dosen dosen = getDosenById(id);
        dosenRepository.delete(dosen);
    }
}
