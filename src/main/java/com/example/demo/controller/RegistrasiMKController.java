package com.example.demo.controller;

import com.example.demo.dto.RegistrasiMKDTO;
import com.example.demo.model.RegistrasiMK;
import com.example.demo.service.RegistrasiMKService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/registrasi-mk")
@RequiredArgsConstructor
public class RegistrasiMKController {

    private final RegistrasiMKService registrasiMKService;

    @PostMapping
    public ResponseEntity<RegistrasiMK> registerMataKuliah(@Valid @RequestBody RegistrasiMKDTO registrasiMKDTO) {
        return new ResponseEntity<>(registrasiMKService.registerMataKuliah(registrasiMKDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistrasiMK> getRegistrationById(@PathVariable Long id) {
        return ResponseEntity.ok(registrasiMKService.getRegistrationById(id));
    }

    @GetMapping
    public ResponseEntity<Page<RegistrasiMK>> getAllRegistrations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(registrasiMKService.getAllRegistrations(
                PageRequest.of(page, size, Sort.by("id"))));
    }

    @GetMapping("/mahasiswa/{mahasiswaId}")
    public ResponseEntity<List<RegistrasiMK>> getRegistrationsByMahasiswa(@PathVariable Long mahasiswaId) {
        return ResponseEntity.ok(registrasiMKService.getRegistrationsByMahasiswa(mahasiswaId));
    }

    @GetMapping("/kelas/{kelasId}")
    public ResponseEntity<List<RegistrasiMK>> getRegistrationsByKelas(@PathVariable Long kelasId) {
        return ResponseEntity.ok(registrasiMKService.getRegistrationsByKelas(kelasId));
    }

    @GetMapping("/dosen/{dosenId}")
    public ResponseEntity<List<RegistrasiMK>> getRegistrationsByDosen(@PathVariable Long dosenId) {
        return ResponseEntity.ok(registrasiMKService.getRegistrationsByDosen(dosenId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<RegistrasiMK> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(registrasiMKService.updateStatus(id, status));
    }

    @PatchMapping("/{id}/nilai")
    public ResponseEntity<RegistrasiMK> updateNilai(
            @PathVariable Long id,
            @RequestParam String nilai) {
        return ResponseEntity.ok(registrasiMKService.updateNilai(id, nilai));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelRegistration(@PathVariable Long id) {
        registrasiMKService.cancelRegistration(id);
        return ResponseEntity.noContent().build();
    }
}
