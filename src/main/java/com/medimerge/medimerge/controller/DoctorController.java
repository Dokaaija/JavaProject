package com.medimerge.medimerge.controller;
import java.util.List;

import com.medimerge.medimerge.Mapper.DoctorToPacjentMapper;
import com.medimerge.medimerge.Mapper.LabAMapper;
import com.medimerge.medimerge.Mapper.LabBMapper;
import com.medimerge.medimerge.PipeAndFilters.MapperFilter;
import com.medimerge.medimerge.PipeAndFilters.MedicalContext;
import com.medimerge.medimerge.PipeAndFilters.MedicalDefaultFilter;
import com.medimerge.medimerge.PipeAndFilters.MedicalValidationFilter;
import com.medimerge.medimerge.PipeAndFilters.RuleFilter;
import com.medimerge.medimerge.PipeAndFilters.SaveFilter;
import com.medimerge.medimerge.model.JsonRequest.LabARequest;
import com.medimerge.medimerge.model.JsonRequest.LabBRequest;
import com.medimerge.medimerge.model.entity.DoctorPatientDTO;
import com.medimerge.medimerge.model.entity.MedicalResult;
import com.medimerge.medimerge.model.repository.MedicalResultRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    private final LabAMapper labAMapper;
    private final LabBMapper labBMapper;
    private final MedicalValidationFilter<LabARequest> labAValidationFilter;
    private final MedicalValidationFilter<LabBRequest> labBValidationFilter;
    private final RuleFilter<LabARequest> labARuleFilter;
    private final RuleFilter<LabBRequest> labBRuleFilter;
    private final MedicalDefaultFilter<LabARequest> labADefaultFilter;
    private final MedicalDefaultFilter<LabBRequest> labBDefaultFilter;
    private final SaveFilter<LabARequest> labASaveFilter;
    private final SaveFilter<LabBRequest> labBSaveFilter;
    private final MedicalResultRepository medicalResultRepository;
    private final DoctorToPacjentMapper doctorToPacjentMapper;

    public DoctorController(
            LabAMapper labAMapper,
            LabBMapper labBMapper,
            MedicalValidationFilter<LabARequest> labAValidationFilter,
            MedicalValidationFilter<LabBRequest> labBValidationFilter,
            RuleFilter<LabARequest> labARuleFilter,
            RuleFilter<LabBRequest> labBRuleFilter,
            MedicalDefaultFilter<LabARequest> labADefaultFilter,
            MedicalDefaultFilter<LabBRequest> labBDefaultFilter,
            SaveFilter<LabARequest> labASaveFilter,
            SaveFilter<LabBRequest> labBSaveFilter,
            MedicalResultRepository medicalResultRepository,
            DoctorToPacjentMapper doctorToPacjentMapper
    ) {
        this.labAMapper = labAMapper;
        this.labBMapper = labBMapper;
        this.labAValidationFilter = labAValidationFilter;
        this.labBValidationFilter = labBValidationFilter;
        this.labARuleFilter = labARuleFilter;
        this.labBRuleFilter = labBRuleFilter;
        this.labADefaultFilter = labADefaultFilter;
        this.labBDefaultFilter = labBDefaultFilter;
        this.labASaveFilter = labASaveFilter;
        this.labBSaveFilter = labBSaveFilter;
        this.doctorToPacjentMapper = doctorToPacjentMapper;
        this.medicalResultRepository = medicalResultRepository;
    }

    @PostMapping("/lab-a")
    public ResponseEntity<MedicalResult> addFromLabA(@RequestBody LabARequest request) {
        MedicalContext<LabARequest> context = new MedicalContext<>(request);

        MapperFilter<LabARequest> mapperFilter = new MapperFilter<>(labAMapper);

        context = labAValidationFilter.execute(context);
        context = mapperFilter.execute(context);
        context = labARuleFilter.execute(context);
        context = labADefaultFilter.execute(context);
        context = labASaveFilter.execute(context);

        return ResponseEntity.status(HttpStatus.CREATED).body(context.getMedicalResult());
    }

    @PostMapping("/lab-b")
    public ResponseEntity<MedicalResult> addFromLabB(@RequestBody LabBRequest request) {
        MedicalContext<LabBRequest> context = new MedicalContext<>(request);

        MapperFilter<LabBRequest> mapperFilter = new MapperFilter<>(labBMapper);

        context = labBValidationFilter.execute(context);
        context = mapperFilter.execute(context);
        context = labBRuleFilter.execute(context);
        context = labBDefaultFilter.execute(context);
        context = labBSaveFilter.execute(context);

        return ResponseEntity.status(HttpStatus.CREATED).body(context.getMedicalResult());
    }
    @GetMapping("/results")
    public ResponseEntity<List<DoctorPatientDTO>> getResultsForDoctor() {
        List<DoctorPatientDTO> results = medicalResultRepository.findAll()
                .stream()
                .map(doctorToPacjentMapper::Map)
                .toList();

        return ResponseEntity.ok(results);
    }
}