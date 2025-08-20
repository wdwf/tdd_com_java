package com.loopw.init_with_tdd.modules.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loopw.init_with_tdd.modules.courses.entities.Course;
import com.loopw.init_with_tdd.modules.courses.repositories.CourseRepository;
import com.loopw.init_with_tdd.modules.courses.services.CreateCourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

  @Autowired
  private CourseRepository repository;

  @PostMapping("/")
  public Course createCourse(@RequestBody Course course) {
    CreateCourseService createCourseService = new CreateCourseService(repository);
    return createCourseService.execute(course);
  }
}
