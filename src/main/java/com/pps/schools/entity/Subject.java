package com.pps.schools.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subjectId;

    private Long schoolId;

    @Column(nullable = false)
    private String subjectName;

    private String subjectCode;

}
