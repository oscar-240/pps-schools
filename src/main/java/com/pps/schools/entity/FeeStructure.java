package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "fee_structures")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class FeeStructure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long feeId;

    private Long schoolId;

    private String grade;           // Baby Class, Primary, Secondary, etc.
    private String feeName;         // Tuition, PTA, Uniform, Exam Fee
    private Double amount;
    private String term;            // Term 1, Term 2, Term 3
    private LocalDate dueDate;

}
