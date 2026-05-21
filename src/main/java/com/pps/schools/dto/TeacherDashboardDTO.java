package com.pps.schools.dto;

import com.pps.schools.entity.Timetable;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeacherDashboardDTO {
    private String welcomeMessage;
    private String classSummary;
    private List<String> assignedClasses;
    private String todayTimetableSummary;
    private List<Timetable> todayTimetable;   // Real today's periods
    private String todayAttendanceSummary;
    private String pendingTasks;
    private String quickActions;
}
