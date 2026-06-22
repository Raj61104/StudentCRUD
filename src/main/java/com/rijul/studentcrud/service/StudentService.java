package com.rijul.studentcrud.service;

import com.rijul.studentcrud.entity.Student;
import com.rijul.studentcrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student updatedStudent) {

        Student student = studentRepository.findById(id).orElse(null);

        if (student != null) {
            student.setName(updatedStudent.getName());
            student.setAge(updatedStudent.getAge());

            return studentRepository.save(student);
        }

        return null;
    }

    public long getStudentCount() {
        return studentRepository.count();
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}