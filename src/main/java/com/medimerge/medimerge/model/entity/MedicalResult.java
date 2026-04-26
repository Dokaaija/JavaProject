package com.medimerge.medimerge.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class MedicalResult {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String patientName;

    private String testCode;

    private BigDecimal value;

    private String unit;

    @Enumerated(EnumType.STRING)
    private ResultStatus status;

    private String sourceLab;
}