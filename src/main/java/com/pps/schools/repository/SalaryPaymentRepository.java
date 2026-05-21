package com.pps.schools.repository;

import com.pps.schools.entity.SalaryPayment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SalaryPaymentRepository extends JpaRepository<SalaryPayment, Long> {
    List<SalaryPayment> findBySchoolId(Long schoolId);
    long countBySchoolIdAndPaymentMonthAfter(Long schoolId, LocalDate date);
}