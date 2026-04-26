package com.medimerge.medimerge.Mapper;

import com.medimerge.medimerge.model.entity.ResultStatus;
import com.medimerge.medimerge.model.entity.DoctorPatientDTO;
import com.medimerge.medimerge.model.entity.MedicalResult;
import org.springframework.stereotype.Component;

@Component
public class DoctorToPacjentMapper implements IMapper<MedicalResult, DoctorPatientDTO> {

    @Override
    public DoctorPatientDTO Map(MedicalResult input) {
        DoctorPatientDTO dto = new DoctorPatientDTO();

        dto.setPatientName(input.getPatientName());
        dto.setResult(formatResult(input));
        dto.setStatusColor(mapStatusToColor(input.getStatus()));

        return dto;
    }

    private String formatResult(MedicalResult medicalResult) {
        return medicalResult.getTestCode()
                + ": "
                + medicalResult.getValue()
                + " "
                + medicalResult.getUnit();
    }

    private String mapStatusToColor(ResultStatus status) {
        if (status == null) {
            return "GRAY";
        }

        return switch (status) {
            case NORMAL -> "GREEN";
            case ABNORMAL -> "YELLOW";
            case CRITICAL -> "RED";
            case PENDING -> "GRAY";
        };
    }


}