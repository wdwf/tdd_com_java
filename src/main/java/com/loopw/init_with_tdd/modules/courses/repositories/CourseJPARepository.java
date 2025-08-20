package com.loopw.init_with_tdd.modules.courses.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.loopw.init_with_tdd.modules.courses.entities.Course;

public interface CourseJPARepository extends JpaRepository<Course, UUID> {
  public Course findByName(String name);
}
