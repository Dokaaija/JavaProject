package com.medimerge.medimerge.service;
import com.medimerge.medimerge.model.entity.MedicalResult;
import com.medimerge.medimerge.model.repository.MedicalResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MedicalResultService {

    private final MedicalResultRepository medicalResultRepository;

    public List<MedicalResult> getAll() {
        return medicalResultRepository.findAll();
    }

    public MedicalResult getById(UUID id) {
        return medicalResultRepository.findById(id)
                .orElseThrow(() -> new MedicalResultNotFoundException(id));
    }

    public MedicalResult create(MedicalResult medicalResult) {
        medicalResult.setId(null);
        return medicalResultRepository.save(medicalResult);
    }

    public MedicalResult update(UUID id, MedicalResult updatedMedicalResult) {
        MedicalResult existingMedicalResult = medicalResultRepository.findById(id)
                .orElseThrow(() -> new MedicalResultNotFoundException(id));

        existingMedicalResult.setPatientName(updatedMedicalResult.getPatientName());
        existingMedicalResult.setTestCode(updatedMedicalResult.getTestCode());
        existingMedicalResult.setValue(updatedMedicalResult.getValue());
        existingMedicalResult.setUnit(updatedMedicalResult.getUnit());
        existingMedicalResult.setStatus(updatedMedicalResult.getStatus());
        existingMedicalResult.setSourceLab(updatedMedicalResult.getSourceLab());

        return medicalResultRepository.save(existingMedicalResult);
    }

    public void delete(UUID id) {
        MedicalResult existingMedicalResult = medicalResultRepository.findById(id)
                .orElseThrow(() -> new MedicalResultNotFoundException(id));

        medicalResultRepository.delete(existingMedicalResult);
    }
}
