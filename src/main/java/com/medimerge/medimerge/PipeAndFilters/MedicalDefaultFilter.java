package com.medimerge.medimerge.PipeAndFilters;

import com.medimerge.medimerge.model.entity.MedicalResult;
import com.medimerge.medimerge.model.entity.ResultStatus;
import org.springframework.stereotype.Component;

@Component
public class MedicalDefaultFilter<TRequest> implements IFilter<TRequest> {

    @Override
    public MedicalContext<TRequest> execute(MedicalContext<TRequest> context) {
        if (context.getMedicalResult() == null) {
            throw new IllegalArgumentException("MedicalResult nie został utworzony przed MedicalDefaultsFilter.");
        }

        MedicalResult medicalResult = context.getMedicalResult();

        if (medicalResult.getStatus() == null || medicalResult.getStatus() == ResultStatus.PENDING) {
            medicalResult.setStatus(ResultStatus.ABNORMAL);
        }

        return context;
    }
}