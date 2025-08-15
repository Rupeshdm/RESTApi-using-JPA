package com.levi.spring_demo_project.repository;

import com.levi.spring_demo_project.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
