package com.pps.schools.repository;

import com.pps.schools.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long>  {

    List<Student> findBySchoolId(Long schoolId);

    List<Student> findByGradeAndSchoolId(String grade, Long schoolId);

    // Custom Query: Get Pupils with their Real Assigned Subjects
    // Simple version - returns pupils. We will enhance subjects later
    @Query("SELECT s FROM Student s WHERE s.schoolId = :schoolId ORDER BY s.grade, s.admissionNumber")
    List<Student> findPupilsWithSubjects(@Param("schoolId") Long schoolId);
    long countBySchoolId(Long schoolId);
    long countBySchoolIdAndGender(Long schoolId, String gender);


    List<Student> findByParentIdAndSchoolId(Long parentId, Long schoolId);
}
