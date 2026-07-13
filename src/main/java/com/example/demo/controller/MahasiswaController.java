package com.example.demo.controller;

import com.example.demo.dto.MahasiswaDTO;
import com.example.demo.model.Mahasiswa;
import com.example.demo.service.MahasiswaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mahasiswa")
@RequiredArgsConstructor
public class MahasiswaController {

    private final MahasiswaService mahasiswaService;

    @PostMapping
    public ResponseEntity<Mahasiswa> createMahasiswa(@Valid @RequestBody MahasiswaDTO mahasiswaDTO) {
        return new ResponseEntity<>(mahasiswaService.createMahasiswa(mahasiswaDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mahasiswa> getMahasiswaById(@PathVariable Long id) {
        return ResponseEntity.ok(mahasiswaService.getMahasiswaById(id));
    }

    @GetMapping("/nim/{nim}")
    public ResponseEntity<Mahasiswa> getMahasiswaByNim(@PathVariable String nim) {
        return ResponseEntity.ok(mahasiswaService.getMahasiswaByNim(nim));
    }

    @GetMapping
    public ResponseEntity<List<Mahasiswa>> getAllMahasiswa() {
        return ResponseEntity.ok(mahasiswaService.getAllMahasiswa());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mahasiswa> updateMahasiswa(@PathVariable Long id, @Valid @RequestBody MahasiswaDTO mahasiswaDTO) {
        return ResponseEntity.ok(mahasiswaService.updateMahasiswa(id, mahasiswaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMahasiswa(@PathVariable Long id) {
        mahasiswaService.deleteMahasiswa(id);
        return ResponseEntity.noContent().build();
    }
}
