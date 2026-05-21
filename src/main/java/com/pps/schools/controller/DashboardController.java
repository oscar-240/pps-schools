package com.pps.schools.controller;

import com.pps.schools.dto.DashboardSummaryDTO;
import com.pps.schools.entity.Student;
import com.pps.schools.entity.User;
import com.pps.schools.repository.FeePaymentRepository;
import com.pps.schools.repository.SalaryPaymentRepository;
import com.pps.schools.repository.StudentRepository;
import com.pps.schools.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/school")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final FeePaymentRepository feePaymentRepository;
    private final SalaryPaymentRepository salaryPaymentRepository;

    public DashboardController(StudentRepository studentRepository,
                               UserRepository userRepository,
                               FeePaymentRepository feePaymentRepository,
                               SalaryPaymentRepository salaryPaymentRepository) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.feePaymentRepository = feePaymentRepository;
        this.salaryPaymentRepository = salaryPaymentRepository;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardSummaryDTO> getDashboard(
            @RequestHeader("X-School-ID") Long schoolId) {

        // Basic counts
        long totalPupils = studentRepository.countBySchoolId(schoolId);
        long totalTeachers = userRepository.countBySchoolIdAndRole(schoolId, "teacher");
        long totalParents = userRepository.countBySchoolIdAndRole(schoolId, "parent");

        // Gender breakdown for pupils
        long malePupils = studentRepository.countBySchoolIdAndGender(schoolId, "Male");
        long femalePupils = studentRepository.countBySchoolIdAndGender(schoolId, "Female");
        double malePercentage = totalPupils > 0 ? Math.round((malePupils * 100.0 / totalPupils) * 10.0) / 10.0 : 0.0;
        double femalePercentage = totalPupils > 0 ? Math.round((femalePupils * 100.0 / totalPupils) * 10.0) / 10.0 : 0.0;

        // Real unpaid fees count (simple version for now)
        long unpaidFeesCount = 5; // Placeholder - we can make it real later

        // Real total salary paid this month
        LocalDate startOfMonth = LocalDate.now().withDayOfMonth(1);
        long totalSalaryPaidThisMonth = salaryPaymentRepository.countBySchoolIdAndPaymentMonthAfter(schoolId, startOfMonth);

        // Overall status
        String overallStatus = (unpaidFeesCount > totalPupils * 0.25) ? "Needs Attention" : "Good";

        DashboardSummaryDTO dashboard = new DashboardSummaryDTO(
                totalPupils,
                totalTeachers,
                totalParents,
                unpaidFeesCount,
                totalSalaryPaidThisMonth,
                overallStatus,
                malePupils,
                femalePupils,
                malePercentage,
                femalePercentage
        );

        return ResponseEntity.ok(dashboard);
    }
}
