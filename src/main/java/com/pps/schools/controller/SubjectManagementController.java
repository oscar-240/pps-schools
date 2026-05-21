package com.pps.schools.controller;

import com.pps.schools.dto.AssignSubjectRequest;
import com.pps.schools.entity.ClassSubject;
import com.pps.schools.entity.Subject;
import com.pps.schools.repository.ClassSubjectRepository;
import com.pps.schools.repository.SubjectRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/school")
@CrossOrigin(origins = "*")

public class SubjectManagementController {

    private final SubjectRepository subjectRepository;
    private final ClassSubjectRepository classSubjectRepository;

    public SubjectManagementController(SubjectRepository subjectRepository,
                                       ClassSubjectRepository classSubjectRepository) {
        this.subjectRepository = subjectRepository;
        this.classSubjectRepository = classSubjectRepository;
    }

    // 1. Create / Add a new Subject (e.g., Mathematics, English, Science)
    @PostMapping("/subjects")
    public ResponseEntity<Subject> createSubject(@RequestBody Subject subject,
                                                 @RequestHeader("X-School-ID") Long schoolId) {
        subject.setSchoolId(schoolId);
        Subject saved = subjectRepository.save(subject);
        return ResponseEntity.ok(saved);
    }

    // 2. Get all subjects for the school
    @GetMapping("/subjects")
    public ResponseEntity<List<Subject>> getAllSubjects(@RequestHeader("X-School-ID") Long schoolId) {
        List<Subject> subjects = subjectRepository.findBySchoolId(schoolId);
        return ResponseEntity.ok(subjects);
    }

    // 3. Assign Subject to a Grade/Class
    @PostMapping("/assign-subject")
    public ResponseEntity<String> assignSubjectToClass(
            @RequestBody AssignSubjectRequest request,
            @RequestHeader("X-School-ID") Long schoolId) {

        ClassSubject classSubject = new ClassSubject();
        classSubject.setSchoolId(schoolId);
        classSubject.setClassId(request.getClassId());
        classSubject.setSubjectId(request.getSubjectId());
        classSubject.setTeacherId(request.getTeacherId());

        classSubjectRepository.save(classSubject);

        return ResponseEntity.ok("Subject assigned to grade/class successfully!");
    }

    // 4. Get all subjects assigned to a particular grade/class
    @GetMapping("/class-subjects/{classId}")
    public ResponseEntity<List<ClassSubject>> getSubjectsForClass(
            @PathVariable Long classId,
            @RequestHeader("X-School-ID") Long schoolId) {

        List<ClassSubject> subjects = classSubjectRepository.findByClassIdAndSchoolId(classId, schoolId);
        return ResponseEntity.ok(subjects);
    }
}

