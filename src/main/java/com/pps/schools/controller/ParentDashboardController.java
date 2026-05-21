package com.pps.schools.controller;

import com.pps.schools.dto.ParentDashboardDTO;
import com.pps.schools.entity.Attendance;
import com.pps.schools.entity.ExamResult;
import com.pps.schools.entity.Student;
import com.pps.schools.entity.User;
import com.pps.schools.repository.AttendanceRepository;
import com.pps.schools.repository.ExamResultRepository;
import com.pps.schools.repository.FeePaymentRepository;
import com.pps.schools.repository.StudentRepository;
import com.pps.schools.repository.UserRepository;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parent")
@CrossOrigin(origins = "*")
public class ParentDashboardController {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final AttendanceRepository attendanceRepository;
    private final ExamResultRepository examResultRepository;
    private final FeePaymentRepository feePaymentRepository;
    private final JwtUtil jwtUtil;

    public ParentDashboardController(StudentRepository studentRepository,
                                     UserRepository userRepository,
                                     AttendanceRepository attendanceRepository,
                                     ExamResultRepository examResultRepository,
                                     FeePaymentRepository feePaymentRepository,
                                     JwtUtil jwtUtil) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.attendanceRepository = attendanceRepository;
        this.examResultRepository = examResultRepository;
        this.feePaymentRepository = feePaymentRepository;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ParentDashboardDTO> getParentDashboard(
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        Long parentId = jwtUtil.extractUserId(token);

        List<Student> children = studentRepository.findByParentIdAndSchoolId(parentId, schoolId);

        String parentName = "Parent";
        User parentUser = userRepository.findById(parentId).orElse(null);
        if (parentUser != null) {
            parentName = parentUser.getFirstName();
        }

        String lastAttendance = "No attendance recorded yet";
        String latestTest = "No test results yet";
        String feeBalanceSummary = "0.00 ZMW";

        if (!children.isEmpty()) {
            Student child = children.get(0);
            Long studentId = child.getStudentId();

            // Latest Attendance
            List<Attendance> attendances = attendanceRepository.findByStudentIdAndSchoolId(studentId, schoolId);
            if (!attendances.isEmpty()) {
                Attendance latest = attendances.get(0);
                lastAttendance = "Last attendance: " + latest.getStatus() + " on " + latest.getAttendanceDate();
            }

            // Latest Test
            List<ExamResult> results = examResultRepository.findByStudentIdAndSchoolId(studentId, schoolId);
            if (!results.isEmpty()) {
                ExamResult latest = results.get(0);
                latestTest = "Latest " + latest.getTestType() + ": " + latest.getMarksObtained() + " (" + latest.getGrade() + ")";
            }

            // Fee Balance
            double totalPaid = feePaymentRepository.findByStudentId(studentId).stream()
                    .filter(p -> p.getSchoolId().equals(schoolId))
                    .mapToDouble(p -> p.getAmountPaid() != null ? p.getAmountPaid() : 0.0)
                    .sum();
            double balance = 1500.0 - totalPaid; // Improve later with FeeStructure
            feeBalanceSummary = String.format("%.2f ZMW", Math.max(0, balance));
        }

        ParentDashboardDTO dashboard = new ParentDashboardDTO(
                "Welcome back, " + parentName + "!",
                children.size(),
                children,
                "You have " + children.size() + " child(ren) enrolled.",
                lastAttendance,
                latestTest,
                "Current fee balance: " + feeBalanceSummary,
                "You can chat with teachers from your child's profile."
        );

        return ResponseEntity.ok(dashboard);
    }
}




