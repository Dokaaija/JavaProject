package com.medimerge.medimerge.Mapper;

import com.medimerge.medimerge.model.JsonRequest.LabBRequest;
import com.medimerge.medimerge.model.entity.MedicalResult;
import com.medimerge.medimerge.model.entity.ResultStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class LabBMapper implements IMapper<LabBRequest, MedicalResult> {

    @Override
    public MedicalResult Map(LabBRequest input) {
        Map<String, String> rawValues = parseRawData(input.getRawData());

        MedicalResult medicalResult = new MedicalResult();

        medicalResult.setPatientName(input.getPatientName());
        medicalResult.setTestCode(mapTestNameToCode(rawValues.get("BADANIE")));
        medicalResult.setValue(new BigDecimal(rawValues.get("WYNIK")));
        medicalResult.setUnit(rawValues.get("JEDNOSTKA"));
        medicalResult.setSourceLab("LAB_B");
        medicalResult.setStatus(ResultStatus.PENDING);

        return medicalResult;
    }



    private Map<String, String> parseRawData(String rawData) {
        return Arrays.stream(rawData.split(";"))
                .map(part -> part.split(":", 2))
                .collect(Collectors.toMap(
                        part -> part[0].trim().toUpperCase(),
                        part -> part[1].trim()
                ));
    }

    private String mapTestNameToCode(String testName) {
        if (testName == null) {
            return null;
        }

        return switch (testName.toLowerCase()) {
            case "glukoza", "cukier" -> "GLUCOSE";
            case "cholesterol" -> "CHOLESTEROL";
            default -> testName.toUpperCase();
        };
    }


}