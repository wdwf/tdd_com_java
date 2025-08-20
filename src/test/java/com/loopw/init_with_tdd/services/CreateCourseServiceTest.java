package com.loopw.init_with_tdd.services;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import com.loopw.init_with_tdd.modules.courses.entities.Course;
import com.loopw.init_with_tdd.modules.courses.repositories.CourseInMemoryRepository;
import com.loopw.init_with_tdd.modules.courses.services.CreateCourseService;

public class CreateCourseServiceTest {

  @Test
  public void should_be_able_to_create_a_new_course() {
    // Criar um novo curso

    // Criar a tabela de curso (entidade)
    // ID, Description, Name, Workload
    Course course = new Course();
    course.setDescription("Curso de Java");
    course.setName("Java Completo");
    course.setWorkload(100);

    // Criar um repositório de curso
    CourseInMemoryRepository repository = new CourseInMemoryRepository();

    // Criar um novo service
    CreateCourseService createCourseService = new CreateCourseService(repository);
    Course createdCourse = createCourseService.execute(course);

    assertNotNull(createdCourse.getId());

  }

  @Test(expected = Error.class)
  public void should_not_be_able_to_create_a_new_course_if_exists() {
    Course course = new Course();
    course.setDescription("Not_Create_Course");
    course.setName("Not_Create_Course");
    course.setWorkload(100);

    CourseInMemoryRepository repository = new CourseInMemoryRepository();
    CreateCourseService createCourseService = new CreateCourseService(repository);
    createCourseService.execute(course);
    createCourseService.execute(course);
  }

}
