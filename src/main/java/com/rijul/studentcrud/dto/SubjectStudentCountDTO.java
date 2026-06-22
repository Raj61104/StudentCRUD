package com.rijul.studentcrud.dto;

public class SubjectStudentCountDTO {

    private String subjectName;
    private long studentCount;

    public SubjectStudentCountDTO(String subjectName, long studentCount) {
        this.subjectName = subjectName;
        this.studentCount = studentCount;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public long getStudentCount() {
        return studentCount;
    }
}