package org.example.studentcourseapi.repository;

import org.example.studentcourseapi.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
