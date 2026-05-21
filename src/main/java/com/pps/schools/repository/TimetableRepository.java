package com.pps.schools.repository;

import com.pps.schools.entity.Timetable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {

    List<Timetable> findByClassIdAndSchoolId(Long classId, Long schoolId);

    List<Timetable> findByDayAndSchoolId(String day, Long schoolId);
    boolean existsByClassIdAndDayAndPeriodNameAndSchoolId(Long classId, String day, String periodName, Long schoolId);
}
