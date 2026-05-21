package com.pps.schools.repository;

import com.pps.schools.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface SubjectRepository extends JpaRepository<Subject, Long> {
    List<Subject> findBySchoolId(Long schoolId);
}
