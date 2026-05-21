package com.pps.schools.dto;

import com.pps.schools.entity.Student;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class PupilWithSubjectsResponse {

    private Student pupil;
    private List<String> subjects;        // List of subject names for the pupil's grade
    private String grade;
}
