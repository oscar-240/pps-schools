package com.pps.schools.repository;

import com.pps.schools.entity.ClassSubject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface ClassSubjectRepository extends JpaRepository<ClassSubject, Long> {
    List<ClassSubject> findByClassIdAndSchoolId(Long classId, Long schoolId);
}
