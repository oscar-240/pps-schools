package com.pps.schools.repository;

import com.pps.schools.entity.FeePayment;
import com.pps.schools.entity.SalaryPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FeePaymentRepository extends JpaRepository<FeePayment, Long> {

    // Find all payments for a specific school
    List<FeePayment> findBySchoolId(Long schoolId);

    // Find all payments made by a specific pupil (important for balance calculation)
    List<FeePayment> findByStudentId(Long studentId);

    // Find payments by student and school (for security)
    List<FeePayment> findByStudentIdAndSchoolId(Long studentId, Long schoolId);
}
