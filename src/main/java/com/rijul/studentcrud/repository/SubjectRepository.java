package com.rijul.studentcrud.repository;

import com.rijul.studentcrud.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    long count();
}