package com.pps.schools.controller;

import com.pps.schools.entity.ExamResult;
import com.pps.schools.entity.Student;
import com.pps.schools.repository.ExamResultRepository;
import com.pps.schools.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/school")
@CrossOrigin(origins = "*")
public class TestResultController {

    private final ExamResultRepository examResultRepository;
    private final StudentRepository studentRepository;

    public TestResultController(ExamResultRepository examResultRepository,
                                StudentRepository studentRepository) {
        this.examResultRepository = examResultRepository;
        this.studentRepository = studentRepository;
    }

    // Teacher uploads test result
    @PostMapping("/upload-test-result")
    public ResponseEntity<ExamResult> uploadTestResult(
            @RequestBody ExamResult result,
            @RequestHeader("X-School-ID") Long schoolId) {

        result.setSchoolId(schoolId);
        result.setUploadDate(java.time.LocalDateTime.now());

        ExamResult saved = examResultRepository.save(result);
        return ResponseEntity.ok(saved);
    }

    // Parent / Pupil View All Test Results
    @GetMapping("/test-results/pupil/{studentId}")
    public ResponseEntity<List<ExamResult>> getTestResultsForPupil(
            @PathVariable Long studentId,
            @RequestHeader("X-School-ID") Long schoolId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Pupil not found"));

        // Security check
        if (!schoolId.equals(student.getSchoolId())) {
            return ResponseEntity.badRequest().body(null);
        }

        List<ExamResult> results = examResultRepository.findByStudentIdAndSchoolId(studentId, schoolId);
        return ResponseEntity.ok(results);
    }

    // View results by test type (test1, test2, test3)
    @GetMapping("/test-results/pupil/{studentId}/type/{testType}")
    public ResponseEntity<List<ExamResult>> getTestResultsByType(
            @PathVariable Long studentId,
            @PathVariable String testType,
            @RequestHeader("X-School-ID") Long schoolId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Pupil not found"));

        if (!schoolId.equals(student.getSchoolId())) {
            return ResponseEntity.badRequest().body(null);
        }

        List<ExamResult> results = examResultRepository.findByStudentIdAndTestTypeAndSchoolId(studentId, testType, schoolId);
        return ResponseEntity.ok(results);
    }
}
