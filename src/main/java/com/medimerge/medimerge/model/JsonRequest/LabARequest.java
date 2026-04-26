package com.medimerge.medimerge.model.JsonRequest;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class LabARequest {

    private String patientName;

    private String testName;

    private BigDecimal result;

    private String scale;
}