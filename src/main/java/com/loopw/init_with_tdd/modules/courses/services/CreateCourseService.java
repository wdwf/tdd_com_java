package com.loopw.init_with_tdd.modules.courses.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.loopw.init_with_tdd.modules.courses.entities.Course;
import com.loopw.init_with_tdd.modules.courses.repositories.CourseJPARepository;
import com.loopw.init_with_tdd.modules.courses.repositories.ICourseRepository;

@Service
public class CreateCourseService {

  private ICourseRepository repository;

  public CreateCourseService(ICourseRepository repository) {
    this.repository = repository;
  }

  public Course execute(Course course) {

    // Validar se o curso existe pelo nome
    Course existedCourse = this.repository.findByName(course.getName());

    // Se sim - retorna erro
    // usamos o Optional - Elimina a necessidade da verificação se um Objeto é nulo
    // e os erros do tipo NullPointerException
    Optional<Course> optionalCourse = Optional.ofNullable(existedCourse);
    if (optionalCourse.isPresent()) {
      throw new Error("Curso já existe!");
    }

    // Se não - Salva e retorna novo curso
    return this.repository.save(course);
  }
}
