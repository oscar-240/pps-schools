package com.pps.schools.controller;


import com.pps.schools.dto.FeeStatusDTO;
import com.pps.schools.entity.FeePayment;
import com.pps.schools.entity.FeeStructure;
import com.pps.schools.entity.SalaryPayment;
import com.pps.schools.entity.Student;
import com.pps.schools.entity.User;
import com.pps.schools.repository.*;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/school")
@CrossOrigin(origins = "*")
public class FinanceController {

    private final FeeStructureRepository feeStructureRepository;
    private final FeePaymentRepository feePaymentRepository;
    private final SalaryPaymentRepository salaryPaymentRepository;
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public FinanceController(FeeStructureRepository feeStructureRepository,
                             FeePaymentRepository feePaymentRepository,
                             SalaryPaymentRepository salaryPaymentRepository,
                             StudentRepository studentRepository,
                             UserRepository userRepository,
                             JwtUtil jwtUtil) {
        this.feeStructureRepository = feeStructureRepository;
        this.feePaymentRepository = feePaymentRepository;
        this.salaryPaymentRepository = salaryPaymentRepository;
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/fee-structure")
    public ResponseEntity<FeeStructure> createFeeStructure(
            @RequestBody FeeStructure feeStructure,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        feeStructure.setSchoolId(schoolId);
        FeeStructure saved = feeStructureRepository.save(feeStructure);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/record-payment")
    public ResponseEntity<FeePayment> recordPayment(
            @RequestBody FeePayment payment,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        payment.setSchoolId(schoolId);
        payment.setPaymentDate(LocalDateTime.now());

        FeePayment saved = feePaymentRepository.save(payment);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/record-salary")
    public ResponseEntity<SalaryPayment> recordSalary(
            @RequestBody SalaryPayment salaryPayment,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        salaryPayment.setSchoolId(schoolId);
        salaryPayment.setPaymentMonth(LocalDateTime.now().toLocalDate());
        salaryPayment.setStatus("paid");

        SalaryPayment saved = salaryPaymentRepository.save(salaryPayment);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/fee-report")
    public ResponseEntity<List<FeeStatusDTO>> getFeeReport(
            @RequestParam String term,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        List<Student> pupils = studentRepository.findBySchoolId(schoolId);

        List<FeeStatusDTO> report = pupils.stream().map(student -> {
            String pupilName = "Unknown Pupil";
            if (student.getUserId() != null) {
                Optional<User> userOpt = userRepository.findById(student.getUserId());
                if (userOpt.isPresent()) {
                    User u = userOpt.get();
                    pupilName = u.getFirstName() + " " + u.getLastName();
                }
            }

            double totalDue = calculateTotalDueForGrade(student.getGrade(), term, schoolId);
            double totalPaid = calculateTotalPaidForPupil(student.getStudentId(), schoolId);
            double balance = totalDue - totalPaid;

            String status = (balance <= 0.01) ? "Paid" : "Unpaid";
            String flag = (balance > 0.01) ? "Red" : "Green";

            return new FeeStatusDTO(
                    student.getAdmissionNumber(),
                    pupilName,
                    student.getGrade(),
                    status,
                    String.format("%.2f", balance),
                    flag
            );
        }).collect(Collectors.toList());

        return ResponseEntity.ok(report);
    }

    private double calculateTotalDueForGrade(String grade, String term, Long schoolId) {
        List<FeeStructure> fees = feeStructureRepository.findBySchoolId(schoolId);
        return fees.stream()
                .filter(f -> f.getGrade() != null && f.getGrade().equalsIgnoreCase(grade) &&
                        f.getTerm() != null && f.getTerm().equalsIgnoreCase(term))
                .mapToDouble(FeeStructure::getAmount)
                .sum();
    }

    private double calculateTotalPaidForPupil(Long studentId, Long schoolId) {
        List<FeePayment> payments = feePaymentRepository.findByStudentId(studentId);
        return payments.stream()
                .filter(p -> p.getSchoolId().equals(schoolId))
                .mapToDouble(p -> p.getAmountPaid() != null ? p.getAmountPaid() : 0.0)
                .sum();
    }
}

