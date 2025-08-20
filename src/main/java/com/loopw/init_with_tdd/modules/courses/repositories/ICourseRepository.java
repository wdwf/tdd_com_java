package com.loopw.init_with_tdd.modules.courses.repositories;

import com.loopw.init_with_tdd.modules.courses.entities.Course;

public interface ICourseRepository {

  public Course findByName(String name);

  public Course save(Course course);

}
