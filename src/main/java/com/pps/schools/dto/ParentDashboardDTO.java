package com.pps.schools.dto;

import com.pps.schools.entity.Student;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ParentDashboardDTO {
    private String welcomeMessage;
    private int numberOfChildren;
    private List<Student> children;

    // Summary fields for parent
    private String summaryMessage;
    private String lastAttendanceSummary;
    private String latestTestSummary;
    private String currentFeeBalanceSummary;
    private String chatPrompt;
}


