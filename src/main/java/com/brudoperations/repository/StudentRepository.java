package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
