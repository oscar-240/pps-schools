package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "exam_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExamResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long resultId;

    private Long schoolId;
    private Long studentId;
    private Long subjectId;

    private String testType;        // "test1", "test2", "test3", "midterm", "final"
    private Double marksObtained;
    private String grade;           // A, B, C, D, E
    private String remarks;

    private Long uploadedBy;        // teacher userId
    private LocalDateTime uploadDate;
}
