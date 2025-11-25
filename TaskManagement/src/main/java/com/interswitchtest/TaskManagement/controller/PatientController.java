package com.interswitchtest.TaskManagement.controller;

import com.interswitchtest.TaskManagement.entities.PatientEntity;
import com.interswitchtest.TaskManagement.entities.Task;
import com.interswitchtest.TaskManagement.repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientRepository patientRepository;

    public ResponseEntity<?> createPatient(@RequestBody PatientEntity patientEntity){
        return ResponseEntity.ok(patientRepository.save(patientEntity));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findByPatientId (@PathVariable long id){

        return ResponseEntity.ok(patientRepository.findById(id));

    }

}
