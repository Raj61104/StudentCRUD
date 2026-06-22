package com.rijul.studentcrud.service;

import com.rijul.studentcrud.entity.Teacher;
import com.rijul.studentcrud.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    public Teacher saveTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElse(null);
    }

    public long getTeacherCount() {
        return teacherRepository.count();
    }

    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}