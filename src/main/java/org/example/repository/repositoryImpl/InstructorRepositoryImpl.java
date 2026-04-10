package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.DatabaseConfig;
import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.repository.InstructorRepository;

import java.util.ArrayList;
import java.util.List;

public class InstructorRepositoryImpl implements InstructorRepository {
    private final EntityManager entityManager = DatabaseConfig.getEntityManager();

    @Override
    public void create(Instructor instructor) {
        entityManager.getTransaction().begin();
        entityManager.persist(instructor);
        entityManager.getTransaction().commit();
        entityManager.close();


    }

    @Override
    public Instructor getById(Long id) {

        entityManager.getTransaction().begin();
        Instructor instructor = entityManager.find(Instructor.class, id);
        entityManager.getTransaction().commit();

        return instructor;
    }

    @Override
    public List<Instructor> getAllInstructor() {


        entityManager.getTransaction().begin();
        List<Instructor> instructors = entityManager.createQuery("select a from  Instructor a", Instructor.class).getResultList();
        entityManager.getTransaction().commit();
        return instructors;


    }

    @Override
    public void update(Long id, Instructor instructor) {

        entityManager.getTransaction().begin();
        Instructor oldinstructor = entityManager.find(Instructor.class, id);
        oldinstructor.setFirstName(instructor.getFirstName());
        oldinstructor.setLastName(instructor.getLastName());
        oldinstructor.setEmail(instructor.getEmail());
        oldinstructor.setPhoneNumber(instructor.getPhoneNumber());
        entityManager.persist(oldinstructor);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public void delete(Long id) {


        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.find(Instructor.class, id));
        entityManager.getTransaction().commit();


    }

  //  / 1.   Инструкторду тузуп анан курска беруу керек

    @Override
    public void assingCourse(Long instructorId, Long courseId) {
        EntityManager entityManager=DatabaseConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Instructor instructor=entityManager.find(Instructor.class,instructorId);
        Course course=entityManager.find(Course.class,courseId);
        instructor.getCourses().add(course);
        course.getInstructors().add(instructor);
        entityManager.merge(instructor);
        entityManager.getTransaction().commit();
        entityManager.close();
    }


    // 5. Инструктордун бардык курстарын ала алышыбыз керек
    @Override
    public List<Course> getInstructorCourses(Long instructorId) {

        EntityManager entityManager=DatabaseConfig.getEntityManager();
        Instructor instructor=entityManager.createQuery(
                "select i FROM Instructor i LEFT JOIN  FETCH i.courses where i.id = :id",Instructor.class)
                .setParameter("id",instructorId)
                .getSingleResult();

        List<Course> courses = instructor.getCourses();

        entityManager.close();
        return courses;

//        EntityManager entityManager = DatabaseConfig.getEntityManager();
//        entityManager.getTransaction().begin();
//        Instructor instructor = entityManager.find(Instructor.class,instructorId);
//        List<Course> courses = instructor.getCourses();
//        entityManager.getTransaction().commit();
//        entityManager.close();
//        return courses;
    }
}











