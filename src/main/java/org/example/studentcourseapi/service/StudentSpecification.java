package org.example.studentcourseapi.service;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.studentcourseapi.entity.Student;
import org.springframework.data.jpa.domain.Specification;


public class StudentSpecification {
    public static Specification<Student>  ageGreaterThan(int age) {
        return (Root<Student> root, CriteriaQuery<?> quary, CriteriaBuilder cb)->
                cb.greaterThan(root.get("age"), age);
    }
}
