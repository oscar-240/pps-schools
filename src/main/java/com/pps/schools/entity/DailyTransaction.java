package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "daily_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class DailyTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    private Long schoolId;
    private Long accountantId;

    private LocalDateTime transactionDate;
    private Double amount;
    private String transactionType;   // fee, salary, expense, other
    private String description;
    private String receiptNumber;
}
