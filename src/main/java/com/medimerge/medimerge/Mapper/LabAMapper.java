package com.medimerge.medimerge.Mapper;
import org.springframework.stereotype.Component;
import com.medimerge.medimerge.model.JsonRequest.LabARequest;
import com.medimerge.medimerge.model.entity.MedicalResult;
import com.medimerge.medimerge.model.entity.ResultStatus;
@Component
public class LabAMapper implements IMapper<LabARequest, MedicalResult> {

    @Override
    public MedicalResult Map(LabARequest input) {
        MedicalResult medicalResult = new MedicalResult();

        medicalResult.setPatientName(input.getPatientName());
        medicalResult.setTestCode(mapTestNameToCode(input.getTestName()));
        medicalResult.setValue(input.getResult());
        medicalResult.setUnit(input.getScale());
        medicalResult.setSourceLab("LAB_A");
        medicalResult.setStatus(ResultStatus.PENDING);

        return medicalResult;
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
