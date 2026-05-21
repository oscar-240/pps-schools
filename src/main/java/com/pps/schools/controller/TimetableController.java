package com.pps.schools.controller;

import com.pps.schools.entity.Timetable;
import com.pps.schools.repository.TimetableRepository;
import com.pps.schools.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/school")
@CrossOrigin(origins = "*")
public class TimetableController {

    private final TimetableRepository timetableRepository;
    private final JwtUtil jwtUtil;

    public TimetableController(TimetableRepository timetableRepository, JwtUtil jwtUtil) {
        this.timetableRepository = timetableRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/timetable")
    public ResponseEntity<?> createTimetableEntry(
            @RequestBody Timetable timetable,
            @RequestHeader("X-School-ID") Long schoolId,
            @RequestHeader("Authorization") String token) {

        timetable.setSchoolId(schoolId);

        boolean exists = timetableRepository.existsByClassIdAndDayAndPeriodNameAndSchoolId(
                timetable.getClassId(), timetable.getDay(), timetable.getPeriodName(), schoolId);

        if (exists) {
            return ResponseEntity.badRequest().body("Timetable entry already exists for this class, day and period.");
        }

        Timetable saved = timetableRepository.save(timetable);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/timetable/weekly/class/{classId}")
    public ResponseEntity<List<Timetable>> getWeeklyTimetableForClass(
            @PathVariable Long classId,
            @RequestHeader("X-School-ID") Long schoolId) {

        List<Timetable> timetable = timetableRepository.findByClassIdAndSchoolId(classId, schoolId);
        return ResponseEntity.ok(timetable);
    }

    @GetMapping("/timetable/day/{day}")
    public ResponseEntity<List<Timetable>> getTimetableForDay(
            @PathVariable String day,
            @RequestHeader("X-School-ID") Long schoolId) {

        List<Timetable> timetable = timetableRepository.findByDayAndSchoolId(day, schoolId);
        return ResponseEntity.ok(timetable);
    }
}


