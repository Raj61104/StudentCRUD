package com.rijul.studentcrud.controller;

import com.rijul.studentcrud.entity.Enrollment;
import com.rijul.studentcrud.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.rijul.studentcrud.dto.EnrollmentDetailsDTO;
import com.rijul.studentcrud.dto.TeacherStudentCountDTO;
import com.rijul.studentcrud.dto.SubjectStudentCountDTO;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping
    public Enrollment createEnrollment(@RequestBody Enrollment enrollment) {
        return enrollmentService.saveEnrollment(enrollment);
    }

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return "Enrollment deleted successfully";
    }

    @GetMapping("/count")
    public long getEnrollmentCount() {
        return enrollmentService.getEnrollmentCount();
    }

    @GetMapping("/details")
    public List<EnrollmentDetailsDTO> getEnrollmentDetails() {
        return enrollmentService.getEnrollmentDetails();
    }

    @GetMapping("/teachers/{teacherId}/student-count")
    public TeacherStudentCountDTO getTeacherStudentCount(
            @PathVariable Long teacherId) {

        return enrollmentService.getTeacherStudentCount(teacherId);
    }

    @GetMapping("/subjects/{subjectId}/student-count")
    public SubjectStudentCountDTO getSubjectStudentCount(
            @PathVariable Long subjectId) {

        return enrollmentService.getSubjectStudentCount(subjectId);
    }
}