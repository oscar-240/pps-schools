package com.pps.schools.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentHistoryDTO {
    private Long paymentId;
    private String feeName;
    private Double amountPaid;
    private LocalDateTime paymentDate;
    private String paymentMethod;
    private String receiptNumber;
    private String status;
}
