package com.interswitchtest.TaskManagement.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "PatientEntity")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PatientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private String gender;

    @OneToOne
    private Task task;

}
