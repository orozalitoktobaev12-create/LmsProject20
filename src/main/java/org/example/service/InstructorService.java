package org.example.service;

import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.entity.Lesson;

import java.util.List;

public interface InstructorService {
    void create(Instructor  instructor);
    Instructor getById(Long id);
    List<Instructor> getAllInstructor();
    void update(Long id,Instructor instructor);
    void delete(Long id);


    //  1.Инструкторду тузуп анан курска беруу керек
    void assignInstructorToCourse(Long instructorId, Long courseId);
    //  5.Инструктордун бардык курстарын ала алышыбыз керек
    List<Course> getInstructorCourse(Long instructorId);





}
