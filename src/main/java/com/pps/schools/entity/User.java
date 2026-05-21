package com.pps.schools.entity;

import jakarta.persistence.*;

import lombok.*;

@Entity

@Table(name = "users")

@Getter

@Setter

@NoArgsConstructor

@AllArgsConstructor



public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private Long schoolId;   // null only for super_admin

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    private String phone;

    @Column(nullable = false)
    private String role;   // super_admin, admin, accountant, head_teacher, teacher, pupil, parent

    private Boolean isActive = true;

}
