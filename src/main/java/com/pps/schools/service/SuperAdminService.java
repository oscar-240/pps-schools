package com.pps.schools.service;

import com.pps.schools.entity.School;
import com.pps.schools.entity.SchoolStatus;
import com.pps.schools.repository.SchoolRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class SuperAdminService {

    private final SchoolRepository schoolRepository;

    public SuperAdminService(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    @Transactional
    public School registerNewSchool(School school) {
        school.setStatus(SchoolStatus.PENDING);
        school.setSubscriptionEndDate(null);

        if (school.getEnabledModules() == null || school.getEnabledModules().trim().isEmpty()) {
            school.setEnabledModules("[\"attendance\",\"exams\",\"fees\",\"timetable\",\"chat\"]");
        }

        return schoolRepository.save(school);
    }

    @Transactional
    public String activateSchoolAfterPayment(Long schoolId, String transactionId) {
        School school = schoolRepository.findById(schoolId)
                .orElseThrow(() -> new RuntimeException("INVALID"));

        school.setStatus(SchoolStatus.ACTIVE);
        school.setSubscriptionEndDate(LocalDate.now().plusYears(1));

        schoolRepository.save(school);
        return "School activated successfully!";
    }
}