package com.example.demo.service.impl;

import com.example.demo.dto.MahasiswaDTO;
import com.example.demo.exception.BadRequestException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Mahasiswa;
import com.example.demo.model.User;
import com.example.demo.repository.MahasiswaRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.MahasiswaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MahasiswaServiceImpl implements MahasiswaService {

    private final MahasiswaRepository mahasiswaRepository;
    private final UserRepository userRepository;

    @Override
    public Mahasiswa createMahasiswa(MahasiswaDTO mahasiswaDTO) {
        if (mahasiswaRepository.existsByNim(mahasiswaDTO.getNim())) {
            throw new BadRequestException("NIM " + mahasiswaDTO.getNim() + " already exists");
        }

        User user = null;
        if (mahasiswaDTO.getUserId() != null) {
            user = userRepository.findById(mahasiswaDTO.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + mahasiswaDTO.getUserId()));
        }

        Mahasiswa mahasiswa = Mahasiswa.builder()
                .nim(mahasiswaDTO.getNim())
                .nama(mahasiswaDTO.getNama())
                .jurusan(mahasiswaDTO.getJurusan())
                .angkatan(mahasiswaDTO.getAngkatan())
                .user(user)
                .build();

        return mahasiswaRepository.save(mahasiswa);
    }

    @Override
    public Mahasiswa getMahasiswaById(Long id) {
        return mahasiswaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa not found with id: " + id));
    }

    @Override
    public Mahasiswa getMahasiswaByNim(String nim) {
        return mahasiswaRepository.findByNim(nim)
                .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa not found with NIM: " + nim));
    }

    @Override
    public Page<Mahasiswa> getAllMahasiswa(Pageable pageable) {
        return mahasiswaRepository.findAll(pageable);
    }

    @Override
    public Mahasiswa updateMahasiswa(Long id, MahasiswaDTO mahasiswaDTO) {
        Mahasiswa mahasiswa = getMahasiswaById(id);

        if (!mahasiswa.getNim().equals(mahasiswaDTO.getNim()) && mahasiswaRepository.existsByNim(mahasiswaDTO.getNim())) {
            throw new BadRequestException("NIM " + mahasiswaDTO.getNim() + " already exists");
        }

        mahasiswa.setNim(mahasiswaDTO.getNim());
        mahasiswa.setNama(mahasiswaDTO.getNama());
        mahasiswa.setJurusan(mahasiswaDTO.getJurusan());
        mahasiswa.setAngkatan(mahasiswaDTO.getAngkatan());

        if (mahasiswaDTO.getUserId() != null) {
            User user = userRepository.findById(mahasiswaDTO.getUserId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + mahasiswaDTO.getUserId()));
            mahasiswa.setUser(user);
        }

        return mahasiswaRepository.save(mahasiswa);
    }

    @Override
    public void deleteMahasiswa(Long id) {
        Mahasiswa mahasiswa = getMahasiswaById(id);
        mahasiswaRepository.delete(mahasiswa);
    }
}
