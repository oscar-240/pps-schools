package com.pps.schools.controller;

import com.pps.schools.entity.Attendance;
import com.pps.schools.repository.AttendanceRepository;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/school")
@CrossOrigin(origins = "*")
public class AttendanceController {

    private final AttendanceRepository attendanceRepository;
    private final JwtUtil jwtUtil;

    public AttendanceController(AttendanceRepository attendanceRepository, JwtUtil jwtUtil) {
        this.attendanceRepository = attendanceRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/mark-attendance")
    public ResponseEntity<Attendance> markAttendance(
            @RequestBody Attendance attendance,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        Long teacherId = jwtUtil.extractUserId(token);

        attendance.setSchoolId(schoolId);
        attendance.setMarkedBy(teacherId);
        if (attendance.getAttendanceDate() == null) {
            attendance.setAttendanceDate(LocalDate.now());
        }

        Attendance saved = attendanceRepository.save(attendance);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/attendance/pupil/{studentId}")
    public ResponseEntity<List<Attendance>> getAttendanceForPupil(
            @PathVariable Long studentId,
            @RequestHeader("X-School-ID") Long schoolId) {

        List<Attendance> records = attendanceRepository.findByStudentIdAndSchoolId(studentId, schoolId);
        return ResponseEntity.ok(records);
    }
}
