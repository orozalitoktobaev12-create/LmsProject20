package org.example.repository;

import org.example.entity.Course;
import org.example.entity.Instructor;

import java.util.List;

public   interface InstructorRepository {
    void create(Instructor  instructor);
    Instructor getById(Long id);
    List<Instructor> getAllInstructor();
    void update(Long id,Instructor instructor);
    void delete(Long id);

    void assingCourse(Long instructorId, Long courseId);

    //  5.Инструктордун бардык курстарын ала алышыбыз керек
    List<Course> getInstructorCourses(Long instructorId);







}
