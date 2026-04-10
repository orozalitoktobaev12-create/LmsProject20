package org.example.repository;

import org.example.entity.Course;
import org.example.entity.Lesson;
import org.example.entity.Student;

import java.util.List;

public interface StudentRepository {
    void  create(Student student);
    Student getById(Long id);
    List<Student> getAllStudent();
    void update(Long id,Student  student);
    void delete(Long id);

    //  2.Студентти курска кошкон озунчо методу болуусу керек
    void assignStudentToCourse(Long  studentId, Long  courseId);

    //7 Cтуденттин баардык курстарын дагы чыгара алышыбыз керек
    List<Course> getStudentCourse(Long studentId);

}
