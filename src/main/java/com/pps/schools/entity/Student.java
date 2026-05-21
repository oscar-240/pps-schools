package com.pps.schools.entity;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    private Long schoolId;

    // Simple foreign key to User (no full @OneToOne relationship for now to avoid complexity)
    @Column(name = "user_id", nullable = false)
    private Long userId;

    private String admissionNumber;

    private LocalDate dateOfBirth;
    private Integer age;
    private String gender;
    private String vulnerabilityStatus;
    private String grade;
    private String contactDetails;
    private String birthRecords;

    private Long classId;
    private Long parentId;

    private String status = "active";
}


