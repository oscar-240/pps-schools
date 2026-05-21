package com.pps.schools.repository;

import com.pps.schools.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByStudentIdAndSchoolId(Long studentId, Long schoolId);

    List<Attendance> findByClassSubjectIdAndAttendanceDateAndSchoolId(
            Long classSubjectId, LocalDate attendanceDate, Long schoolId);
}
