package com.medimerge.medimerge.controller;

import com.medimerge.medimerge.model.entity.MedicalResult;
import com.medimerge.medimerge.service.MedicalResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/medical-results")
@RequiredArgsConstructor
public class MedicalResultController {

    private final MedicalResultService medicalResultService;

    @GetMapping
    public ResponseEntity<List<MedicalResult>> getAllMedicalResults() {
        List<MedicalResult> medicalResults = medicalResultService.getAll();
        return ResponseEntity.ok(medicalResults);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicalResult> getMedicalResultById(@PathVariable UUID id) {
        MedicalResult medicalResult = medicalResultService.getById(id);
        return ResponseEntity.ok(medicalResult);
    }

    @PostMapping
    public ResponseEntity<MedicalResult> createMedicalResult(@RequestBody MedicalResult medicalResult) {
        MedicalResult createdMedicalResult = medicalResultService.create(medicalResult);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMedicalResult);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicalResult> updateMedicalResult(
            @PathVariable UUID id,
            @RequestBody MedicalResult medicalResult
    ) {
        MedicalResult updatedMedicalResult = medicalResultService.update(id, medicalResult);
        return ResponseEntity.ok(updatedMedicalResult);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicalResult(@PathVariable UUID id) {
        medicalResultService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
