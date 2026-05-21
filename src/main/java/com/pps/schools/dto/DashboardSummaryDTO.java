package com.pps.schools.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummaryDTO {
    private long totalPupils;
    private long totalTeachers;
    private long totalParents;
    private long unpaidFeesCount;
    private long totalSalaryPaidThisMonth;
    private String overallStatus;

    // Gender breakdown
    private long malePupils;
    private long femalePupils;
    private double malePercentage;
    private double femalePercentage;
}
