package com.interswitchtest.TaskManagement.repositories;

import com.interswitchtest.TaskManagement.entities.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<PatientEntity, Long> {
}
