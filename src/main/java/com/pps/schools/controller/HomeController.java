package com.pps.schools.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String welcome() {
        return """
                <h1>Welcome to PPS SCHOOLS Management System</h1>
                <p><strong>System is Running Successfully!</strong></p>
                <hr>
                <h3>Available Endpoints:</h3>
                <ul>
                    <li><a href="/api/superadmin/login">Super Admin Login</a></li>
                    <li><a href="/api/teacher/dashboard">Teacher Dashboard</a></li>
                    <li><a href="/api/parent/dashboard">Parent Dashboard</a></li>
                    <li><a href="/api/school/dashboard">School Admin Dashboard</a></li>
                </ul>
                <p><em>Built with Spring Boot + PostgreSQL + Docker</em></p>
                """;
    }
}
