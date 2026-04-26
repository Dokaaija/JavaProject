package com.medimerge.medimerge.PipeAndFilters;

import com.medimerge.medimerge.model.repository.MedicalResultRepository;
import org.springframework.stereotype.Component;

@Component
public class SaveFilter<TRequest> implements IFilter<TRequest> {

    private final MedicalResultRepository medicalResultRepository;

    public SaveFilter(MedicalResultRepository medicalResultRepository) {
        this.medicalResultRepository = medicalResultRepository;
    }

    @Override
    public MedicalContext<TRequest> execute(MedicalContext<TRequest> context) {
        if (context.getMedicalResult() == null) {
            throw new IllegalArgumentException("MedicalResult nie został utworzony przed SaveFilter.");
        }

        context.setMedicalResult(
                medicalResultRepository.save(context.getMedicalResult())
        );

        return context;
    }
}