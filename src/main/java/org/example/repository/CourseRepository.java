package org.example.repository;

import org.example.entity.Course;

import java.util.List;

public interface CourseRepository {
    void create(Course courses);
    Course getById(Long id);
    List<Course> getAllCourse();
    void update(Long id,Course courses);
    void delete(Long id);
    //  3.  Курска инструкторду берген(assign) метод болсун
    void assignCourseToInstructor(Long courseId, Long instructorId);
    //  6.  Курстун сабактарын, студенттерин чыгарган метод болсун
    void getCourseLessonsAndStudents(Long courseId);


}
