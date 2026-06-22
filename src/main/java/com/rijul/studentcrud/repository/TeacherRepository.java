package com.rijul.studentcrud.repository;

import com.rijul.studentcrud.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    long count();
}