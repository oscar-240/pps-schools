package com.pps.schools.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Notice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long noticeId;

    private Long schoolId;

    private String title;
    private String content;

    private Long postedBy;
    private LocalDateTime postedDate = LocalDateTime.now();

    private String targetRole;   // all, student, parent, teacher
}
