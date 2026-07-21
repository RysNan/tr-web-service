package com.example.demo.controller;

import com.example.demo.dto.DosenDTO;
import com.example.demo.model.Dosen;
import com.example.demo.service.DosenService;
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
@RequestMapping("/api/dosen")
@RequiredArgsConstructor
public class DosenController {

    private final DosenService dosenService;

    @PostMapping
    public ResponseEntity<Dosen> createDosen(@Valid @RequestBody DosenDTO dosenDTO) {
        return new ResponseEntity<>(dosenService.createDosen(dosenDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dosen> getDosenById(@PathVariable Long id) {
        return ResponseEntity.ok(dosenService.getDosenById(id));
    }

    @GetMapping("/nidn/{nidn}")
    public ResponseEntity<Dosen> getDosenByNidn(@PathVariable String nidn) {
        return ResponseEntity.ok(dosenService.getDosenByNidn(nidn));
    }

    @GetMapping
    public ResponseEntity<Page<Dosen>> getAllDosen(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(dosenService.getAllDosen(
                PageRequest.of(page, size, Sort.by("id"))));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dosen> updateDosen(@PathVariable Long id, @Valid @RequestBody DosenDTO dosenDTO) {
        return ResponseEntity.ok(dosenService.updateDosen(id, dosenDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDosen(@PathVariable Long id) {
        dosenService.deleteDosen(id);
        return ResponseEntity.noContent().build();
    }
}
