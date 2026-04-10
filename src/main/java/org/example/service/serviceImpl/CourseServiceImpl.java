package org.example.service.serviceImpl;

import org.example.entity.Course;
import org.example.repository.CourseRepository;
import org.example.repository.repositoryImpl.CourseRepositoryImpl;
import org.example.service.CourseService;

import java.util.List;

public class CourseServiceImpl implements CourseService {
    public static CourseRepository courseRepository = new CourseRepositoryImpl();

    @Override
    public void create(Course courses) {

        courseRepository.create(courses);

    }

    @Override
    public Course getById(Long id) {

        return courseRepository.getById(id);
    }

    @Override
    public List<Course> getAllCourse() {


        return courseRepository.getAllCourse();
    }

    @Override
    public void update(Long id, Course courses) {

        courseRepository.update(id, courses);

    }

    @Override
    public void delete(Long id) {
        courseRepository.delete(id);


    }


    // 3.Курска инструкторду берген(assign) метод болсун

    @Override
    public void assignCourseToInstructor(Long courseId, Long instructorId) {
        courseRepository.assignCourseToInstructor(courseId, instructorId);
    }

    @Override
    public void getCourseLessonAndStudent(Long courseId) {
        courseRepository.getCourseLessonsAndStudents(courseId);

    }
}


