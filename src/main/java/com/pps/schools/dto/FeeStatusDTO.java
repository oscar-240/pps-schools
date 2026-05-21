package com.pps.schools.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeeStatusDTO {
    private String admissionNumber;
    private String pupilName;
    private String grade;
    private String paymentStatus;
    private String balance;
    private String flag;
    private String paymentHistoryLink;   // New field

    public FeeStatusDTO(String admissionNumber, String pupilName, String grade, String status, String format, String flag) {
    }
}
