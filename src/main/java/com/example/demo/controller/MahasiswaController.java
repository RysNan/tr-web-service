package com.example.demo.controller;

import com.example.demo.dto.MahasiswaDTO;
import com.example.demo.dto.IpkResponse;
import com.example.demo.model.Mahasiswa;
import com.example.demo.service.MahasiswaService;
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
@RequestMapping("/api/mahasiswa")
@RequiredArgsConstructor
public class MahasiswaController {

    private final MahasiswaService mahasiswaService;
    private final RegistrasiMKService registrasiMKService;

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
    public ResponseEntity<Page<Mahasiswa>> getAllMahasiswa(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(mahasiswaService.getAllMahasiswa(
                PageRequest.of(page, size, Sort.by("id"))));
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

    @GetMapping("/{id}/ipk")
    public ResponseEntity<IpkResponse> getIpk(@PathVariable Long id) {
        return ResponseEntity.ok(registrasiMKService.calculateIpk(id));
    }

    @GetMapping("/{id}/ips/{semester}")
    public ResponseEntity<IpkResponse> getIps(@PathVariable Long id, @PathVariable Integer semester) {
        return ResponseEntity.ok(registrasiMKService.calculateIps(id, semester));
    }
}
