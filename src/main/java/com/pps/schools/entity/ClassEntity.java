package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "classes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long classId;

    private Long schoolId;

    @Column(nullable = false)
    private String className;        // Grade 8, Baby Class, Form 3, etc.

    private String section;          // A, B, C
    private String academicYear;
    private Integer capacity = 40;

    private Long classTeacherId;
}
