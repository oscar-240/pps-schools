package com.pps.schools.controller;

import com.pps.schools.dto.TeacherDashboardDTO;
import com.pps.schools.entity.Timetable;
import com.pps.schools.entity.User;
import com.pps.schools.repository.TimetableRepository;
import com.pps.schools.repository.UserRepository;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
@CrossOrigin(origins = "*")
public class TeacherDashboardController {

    private final UserRepository userRepository;
    private final TimetableRepository timetableRepository;
    private final JwtUtil jwtUtil;

    public TeacherDashboardController(UserRepository userRepository,
                                      TimetableRepository timetableRepository,
                                      JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.timetableRepository = timetableRepository;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<TeacherDashboardDTO> getTeacherDashboard(
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        Long teacherId = jwtUtil.extractUserId(token);

        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        String today = "Monday"; // TODO: Make dynamic later

        List<Timetable> todayTimetable = timetableRepository.findByDayAndSchoolId(today, schoolId);

        List<Timetable> myTodayTimetable = todayTimetable.stream()
                .filter(t -> t.getTeacherId() != null && t.getTeacherId().equals(teacherId))
                .toList();

        TeacherDashboardDTO dashboard = new TeacherDashboardDTO(
                "Welcome back, " + teacher.getFirstName() + " " + teacher.getLastName() + "!",
                "You are assigned to 3 classes this term.",
                List.of("Grade 5 - Mathematics", "Grade 6 - Science", "Grade 7 - English"),
                "Today's timetable: " + myTodayTimetable.size() + " periods",
                myTodayTimetable,
                "Today's attendance: 28/30 students marked",
                "Pending test uploads: Test2 for Grade 5",
                "Quick actions: Mark Attendance | Upload Results | View Full Timetable"
        );

        return ResponseEntity.ok(dashboard);
    }
}


