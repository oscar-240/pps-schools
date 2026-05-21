package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "attendance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attendanceId;

    private Long schoolId;
    private Long studentId;
    private Long classSubjectId;     // Direct ID, not nested

    private LocalDate attendanceDate;
    private String status;           // "present", "absent", "late", "excused"

    private Long markedBy;           // teacher userId
}        // teacher id


