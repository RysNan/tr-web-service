package com.example.demo.controller;

import com.example.demo.dto.KelasDTO;
import com.example.demo.model.Kelas;
import com.example.demo.service.KelasService;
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
@RequestMapping("/api/kelas")
@RequiredArgsConstructor
public class KelasController {

    private final KelasService kelasService;

    @PostMapping
    public ResponseEntity<Kelas> createKelas(@Valid @RequestBody KelasDTO kelasDTO) {
        return new ResponseEntity<>(kelasService.createKelas(kelasDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kelas> getKelasById(@PathVariable Long id) {
        return ResponseEntity.ok(kelasService.getKelasById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAllKelas(
            @RequestParam(required = false) String tahunAjaran,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        if (tahunAjaran != null) {
            return ResponseEntity.ok(kelasService.getKelasByTahunAjaran(tahunAjaran));
        }
        return ResponseEntity.ok(kelasService.getAllKelas(
                PageRequest.of(page, size, Sort.by("id"))));
    }

    @GetMapping("/dosen/{dosenId}")
    public ResponseEntity<List<Kelas>> getKelasByDosen(@PathVariable Long dosenId) {
        return ResponseEntity.ok(kelasService.getKelasByDosen(dosenId));
    }

    @GetMapping("/mata-kuliah/{mataKuliahId}")
    public ResponseEntity<List<Kelas>> getKelasByMataKuliah(@PathVariable Long mataKuliahId) {
        return ResponseEntity.ok(kelasService.getKelasByMataKuliah(mataKuliahId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Kelas> updateKelas(@PathVariable Long id, @Valid @RequestBody KelasDTO kelasDTO) {
        return ResponseEntity.ok(kelasService.updateKelas(id, kelasDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteKelas(@PathVariable Long id) {
        kelasService.deleteKelas(id);
        return ResponseEntity.noContent().build();
    }
}
