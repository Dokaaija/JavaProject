package com.medimerge.medimerge.model.JsonRequest;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LabBRequest {

    private String patientName;

    private String rawData;
}