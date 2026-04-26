package com.medimerge.medimerge.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorPatientDTO {

    private String patientName;

    private String result;

    private String statusColor;
}