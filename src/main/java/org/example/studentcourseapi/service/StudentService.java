package org.example.studentcourseapi.service;

import lombok.RequiredArgsConstructor;
import org.example.studentcourseapi.entity.Student;
import org.example.studentcourseapi.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public Student getByName(String name) {
        return studentRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Student tapılmadı: " + name));
    }

    public List<Student> getStudentsOlderThan20() {
        return studentRepository.findAll(
                StudentSpecification.ageGreaterThan(20)
        );
    }


    public List<Student> getAllStudentsWithCourses() {
        return studentRepository.findAllWithCourses();

    }
}
