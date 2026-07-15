package com.example.demo.controller;

import com.example.demo.dto.MataKuliahDTO;
import com.example.demo.model.MataKuliah;
import com.example.demo.service.MataKuliahService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mata-kuliah")
@RequiredArgsConstructor
public class MataKuliahController {

    private final MataKuliahService mataKuliahService;

    @PostMapping
    public ResponseEntity<MataKuliah> createMataKuliah(@Valid @RequestBody MataKuliahDTO mataKuliahDTO) {
        return new ResponseEntity<>(mataKuliahService.createMataKuliah(mataKuliahDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MataKuliah> getMataKuliahById(@PathVariable Long id) {
        return ResponseEntity.ok(mataKuliahService.getMataKuliahById(id));
    }

    @GetMapping("/kode/{kodeMk}")
    public ResponseEntity<MataKuliah> getMataKuliahByKode(@PathVariable String kodeMk) {
        return ResponseEntity.ok(mataKuliahService.getMataKuliahByKode(kodeMk));
    }

    @GetMapping
    public ResponseEntity<List<MataKuliah>> getAllMataKuliah() {
        return ResponseEntity.ok(mataKuliahService.getAllMataKuliah());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MataKuliah> updateMataKuliah(@PathVariable Long id, @Valid @RequestBody MataKuliahDTO mataKuliahDTO) {
        return ResponseEntity.ok(mataKuliahService.updateMataKuliah(id, mataKuliahDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMataKuliah(@PathVariable Long id) {
        mataKuliahService.deleteMataKuliah(id);
        return ResponseEntity.noContent().build();
    }

    // === FITUR 3: Set Prasyarat Mata Kuliah ===

    @PutMapping("/{id}/prasyarat")
    public ResponseEntity<MataKuliah> setPrerequisites(
            @PathVariable Long id,
            @RequestBody List<Long> prasyaratIds) {
        return ResponseEntity.ok(mataKuliahService.setPrerequisites(id, prasyaratIds));
    }
}

