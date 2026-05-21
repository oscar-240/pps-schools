package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fee_payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeePayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private Long schoolId;
    private Long studentId;
    private Long feeId;

    private Double amountPaid;

    private LocalDateTime paymentDate;        // Must be LocalDateTime

    private String paymentMethod;
    private String receiptNumber;
    private String status = "paid";

}
