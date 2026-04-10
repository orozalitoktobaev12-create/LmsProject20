package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.DatabaseConfig;
import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.entity.Lesson;
import org.example.entity.Student;
import org.example.repository.CourseRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CourseRepositoryImpl implements CourseRepository {
    private final EntityManager entityManager = DatabaseConfig.getEntityManager();

    @Override
    public void create(Course courses) {
        EntityManager entityManager = DatabaseConfig.getEntityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(courses);
        entityManager.getTransaction().commit();
        entityManager.close();
    }

    @Override
    public Course getById(Long id) {

        entityManager.getTransaction().begin();
        Course course = entityManager.find(Course.class, id);
        entityManager.getTransaction().commit();

        return course;
    }


    @Override
    public List<Course> getAllCourse() {

        entityManager.getTransaction().begin();
        List<Course> courses = entityManager.createQuery("select a from Course a", Course.class).getResultList();
        entityManager.getTransaction().commit();
        return courses;


    }

    @Override
    public void update(Long id, Course courses) {

        entityManager.getTransaction().begin();
        Course oldCourse = entityManager.find(Course.class, id);
        oldCourse.setTitle(courses.getTitle());
        oldCourse.setDate_of_start(courses.getDate_of_start());
        oldCourse.setDescription(courses.getDescription());
        entityManager.persist(oldCourse);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public void delete(Long id) {
        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.find(Course.class, id));
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    // 3.  Курска инструкторду берген(assign) метод болсун

    @Override
    public void assignCourseToInstructor(Long courseId, Long instructorId) {

        EntityManager entityManager = DatabaseConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Course course = entityManager.find(Course.class, courseId);
        Instructor instructor = entityManager.find(Instructor.class, instructorId);
        course.getInstructors().add(instructor);
        instructor.getCourses().add(course);
        entityManager.merge(course);
        entityManager.merge(instructor);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

//   6. Курстун сабактарын, студенттерин чыгарган метод болсун

    @Override
    public void getCourseLessonsAndStudents(Long courseId) {

        EntityManager entityManager = DatabaseConfig.getEntityManager();
        Course course = entityManager.find(Course.class, courseId);

        if (course != null) {
            System.out.println("Курстун аты: " + course.getTitle());

            System.out.println("САБАКТАРЫ:");
            for (Lesson l : course.getLessons()) {
                System.out.println(" - " + l.getTitle());
            }

            System.out.println("СТУДЕНТТЕРИ:");
            for (Student s : course.getStudents()) {
                System.out.println("- " + s.getFirstName());
            }
        } else {
            System.out.println("Курс табылган жок!");
        }
        entityManager.close();
    }
}




