package org.example.studentcourseapi.repository;

import org.example.studentcourseapi.entity.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository  extends JpaRepository<Student, Long> , JpaSpecificationExecutor<Student> {

    Optional<Student> findByName(@Param("name") String name);

    @EntityGraph(attributePaths = {"courses"})
    @Query("SELECT s FROM Student s")
    List<Student> findAllWithCourses();

    @EntityGraph(attributePaths = {"courses"})
    @Query("SELECT s FROM Student s WHERE s.id = :id")
    Optional<Student> findByIdWithCourse(@Param("id") Long id);


}
