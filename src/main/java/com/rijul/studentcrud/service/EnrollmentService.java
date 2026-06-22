package com.rijul.studentcrud.service;

import com.rijul.studentcrud.dto.EnrollmentDetailsDTO;
import com.rijul.studentcrud.entity.Enrollment;
import com.rijul.studentcrud.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.rijul.studentcrud.dto.TeacherStudentCountDTO;
import com.rijul.studentcrud.dto.SubjectStudentCountDTO;

import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public Enrollment saveEnrollment(
            Enrollment enrollment
    ) {

        Long studentId =
                enrollment.getStudent().getId();

        Long teacherId =
                enrollment.getTeacher().getTeacherId();

        boolean exists =
                enrollmentRepository
                        .existsByStudentIdAndTeacherTeacherId(
                                studentId,
                                teacherId
                        );

        if (exists) {
            throw new RuntimeException(
                    "Student is already enrolled with this teacher"
            );
        }

        return enrollmentRepository.save(
                enrollment
        );
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id).orElse(null);
    }

    public void deleteEnrollment(Long id) {
        enrollmentRepository.deleteById(id);
    }

    public long getEnrollmentCount() {
        return enrollmentRepository.count();
    }

    public List<EnrollmentDetailsDTO> getEnrollmentDetails() {
        return enrollmentRepository.getEnrollmentDetails();
    }

    public TeacherStudentCountDTO getTeacherStudentCount(Long teacherId) {
        return enrollmentRepository.getTeacherStudentCount(teacherId);
    }

    public SubjectStudentCountDTO getSubjectStudentCount(Long subjectId) {
        return enrollmentRepository.getSubjectStudentCount(subjectId);
    }


}