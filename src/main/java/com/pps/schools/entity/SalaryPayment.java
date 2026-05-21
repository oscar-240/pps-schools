package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "salary_payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class SalaryPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long salaryId;

    private Long schoolId;
    private Long employeeId;        // userId of teacher/admin etc.
    private Double amount;
    private LocalDate paymentMonth;
    private String paymentMethod;
    private String status = "paid";
    private Long paidBy;            // accountant id
}


