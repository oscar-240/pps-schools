package com.pps.schools.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalaryReportDTO {
    private Long salaryId;
    private String employeeName;
    private Double amount;
    private String paymentMonth;
    private String paymentMethod;
    private String status;
}
