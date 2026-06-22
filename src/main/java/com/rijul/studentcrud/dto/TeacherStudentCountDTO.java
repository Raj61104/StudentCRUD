package com.rijul.studentcrud.dto;

public class TeacherStudentCountDTO {

    private String teacherName;
    private long studentCount;

    public TeacherStudentCountDTO(String teacherName, long studentCount) {
        this.teacherName = teacherName;
        this.studentCount = studentCount;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public long getStudentCount() {
        return studentCount;
    }
}