package com.rijul.studentcrud.dto;

public class EnrollmentDetailsDTO {

    private String studentName;
    private String teacherName;
    private String subjectName;

    public EnrollmentDetailsDTO(
            String studentName,
            String teacherName,
            String subjectName) {

        this.studentName = studentName;
        this.teacherName = teacherName;
        this.subjectName = subjectName;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public String getSubjectName() {
        return subjectName;
    }
}