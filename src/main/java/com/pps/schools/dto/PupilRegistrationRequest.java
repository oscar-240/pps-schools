package com.pps.schools.dto;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class PupilRegistrationRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private String admissionNumber;
    private LocalDate dateOfBirth;
    private Integer age;
    private String gender;
    private String vulnerabilityStatus;
    private String grade;
    private String contactDetails;
    private String birthRecords;
    private Long parentId;
}
