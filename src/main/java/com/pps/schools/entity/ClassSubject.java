package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "class_subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ClassSubject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long classSubjectId;

    private Long schoolId;
    private Long classId;
    private Long subjectId;
    private Long teacherId;        // Teacher assigned to this subject in this class
}
