package com.brudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.brudoperations.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
