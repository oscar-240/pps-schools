package com.pps.schools.repository;

import com.pps.schools.entity.ExamResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExamResultRepository extends JpaRepository<ExamResult, Long> {

    List<ExamResult> findByStudentIdAndSchoolId(Long studentId, Long schoolId);

    List<ExamResult> findByStudentIdAndTestTypeAndSchoolId(Long studentId, String testType, Long schoolId);
}
