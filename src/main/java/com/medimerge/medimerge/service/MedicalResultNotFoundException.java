package com.medimerge.medimerge.service;

import java.util.UUID;

public class MedicalResultNotFoundException extends RuntimeException {

    public MedicalResultNotFoundException(UUID id) {
        super("Medical result with id " + id + " not found");
    }
}
