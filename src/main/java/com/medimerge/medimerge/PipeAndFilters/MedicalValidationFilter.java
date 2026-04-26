package com.medimerge.medimerge.PipeAndFilters;

import com.medimerge.medimerge.model.JsonRequest.LabARequest;
import com.medimerge.medimerge.model.JsonRequest.LabBRequest;
import org.springframework.stereotype.Component;
@Component
public class MedicalValidationFilter<TRequest> implements IFilter<TRequest> {

    @Override
    public MedicalContext<TRequest> execute(MedicalContext<TRequest> context) {
        System.out.println("Walidacja działa");

        if (context == null) {
            throw new IllegalArgumentException("MedicalContext jest nullem.");
        }

        if (context.getRequest() == null) {
            throw new IllegalArgumentException("Request jest nullem.");
        }

        Object request = context.getRequest();

        if (request instanceof LabARequest labARequest) {
            validateLabARequest(labARequest);
        } else if (request instanceof LabBRequest labBRequest) {
            validateLabBRequest(labBRequest);
        } else {
            throw new IllegalArgumentException("Nieobsługiwany typ requestu.");
        }

        return context;
    }

    private void validateLabARequest(LabARequest request) {
        if (isNullOrBlank(request.getPatientName())) {
            throw new IllegalArgumentException("PatientName jest wymagane.");
        }

        if (isNullOrBlank(request.getTestName())) {
            throw new IllegalArgumentException("TestName jest wymagane.");
        }
    }

    private void validateLabBRequest(LabBRequest request) {
        if (isNullOrBlank(request.getPatientName())) {
            throw new IllegalArgumentException("PatientName jest wymagane.");
        }

        if (isNullOrBlank(request.getRawData())) {
            throw new IllegalArgumentException("RawData jest wymagane.");
        }
    }

    private boolean isNullOrBlank(String value) {
        return value == null || value.isBlank();
    }
}