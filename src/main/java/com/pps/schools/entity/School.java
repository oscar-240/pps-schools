package com.pps.schools.entity;

import com.pps.schools.entity.SchoolStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "schools")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long schoolId;

    @Column(nullable = false, unique = true)
    private String schoolName;

    private String subdomain;
    private String logoUrl;
    private String primaryColor = "#0d6efd";

    @Enumerated(EnumType.STRING)
    private SchoolStatus status = SchoolStatus.PENDING;

    private LocalDate subscriptionEndDate;

    @Column(columnDefinition = "jsonb")
    private String enabledModules;

    public void setDefaultModules() {
        if (this.enabledModules == null || this.enabledModules.trim().isEmpty()) {
            this.enabledModules = "[\"attendance\",\"exams\",\"fees\",\"timetable\",\"chat\"]";
        }
    }
}