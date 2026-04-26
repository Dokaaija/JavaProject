package com.medimerge.medimerge.PipeAndFilters;

import com.medimerge.medimerge.model.entity.MedicalResult;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicalContext<TRequest> {

    private TRequest request;

    private MedicalResult medicalResult;

    public MedicalContext(TRequest request) {
        this.request = request;
    }
}
