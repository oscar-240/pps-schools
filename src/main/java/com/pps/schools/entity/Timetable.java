package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "timetable")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Timetable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long timetableId;

    private Long schoolId;
    private Long classId;
    private Long subjectId;
    private Long teacherId;

    private String day;               // "Monday", "Tuesday", etc.
    private LocalTime startTime;
    private LocalTime endTime;
    private String periodName;        // "Period 1", "Period 2", etc.
}
