package com.pps.schools.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class AssignSubjectRequest {

    private Long classId;      // Grade / Class ID
    private Long subjectId;
    private Long teacherId;    // Optional - teacher assigned to teach this subject
}


