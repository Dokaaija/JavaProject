package com.medimerge.medimerge.model.repository;

import com.medimerge.medimerge.model.entity.MedicalResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MedicalResultRepository extends JpaRepository<MedicalResult, UUID> {
}
