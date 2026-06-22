package com.rijul.studentcrud.repository;

import com.rijul.studentcrud.dto.EnrollmentDetailsDTO;
import com.rijul.studentcrud.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.rijul.studentcrud.dto.TeacherStudentCountDTO;
import org.springframework.data.repository.query.Param;
import com.rijul.studentcrud.dto.SubjectStudentCountDTO;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentIdAndTeacherTeacherId(
            Long studentId,
            Long teacherId
    );

    @Query("""
           SELECT new com.rijul.studentcrud.dto.EnrollmentDetailsDTO(
               e.student.name,
               e.teacher.name,
               e.teacher.subject.name
           )
           FROM Enrollment e
           """)
    List<EnrollmentDetailsDTO> getEnrollmentDetails();

    @Query("""
       SELECT new com.rijul.studentcrud.dto.TeacherStudentCountDTO(
           t.name,
           COUNT(e)
       )
       FROM Enrollment e
       JOIN e.teacher t
       WHERE t.teacherId = :teacherId
       GROUP BY t.name
       """)
    TeacherStudentCountDTO getTeacherStudentCount(
            @Param("teacherId") Long teacherId);

    @Query("""
       SELECT new com.rijul.studentcrud.dto.SubjectStudentCountDTO(
           s.name,
           COUNT(e)
       )
       FROM Enrollment e
       JOIN e.teacher t
       JOIN t.subject s
       WHERE s.courseId = :subjectId
       GROUP BY s.name
       """)
    SubjectStudentCountDTO getSubjectStudentCount(
            @Param("subjectId") Long subjectId);

}