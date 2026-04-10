package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.DatabaseConfig;
import org.example.entity.Course;
import org.example.entity.Lesson;
import org.example.entity.Student;
import org.example.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {
    private  final EntityManager entityManager= DatabaseConfig.getEntityManager();
    @Override
    public void create(Student student) {
        entityManager.getTransaction().begin();
        entityManager.persist(student);
        entityManager.getTransaction().commit();
        entityManager.close();



    }

    @Override
    public Student getById(Long id) {

        entityManager.getTransaction().begin();
        Student  student= entityManager.find(Student.class,id);
        entityManager.getTransaction().commit();
        return   student;
    }

    @Override
    public List<Student> getAllStudent() {
        entityManager.getTransaction().begin();
        List<Student>   students=entityManager.createQuery("select a from  Student a", Student.class).getResultList();
        entityManager.getTransaction().commit();


        return   students;
    }

    @Override
    public void update(Long id, Student student) {

        entityManager.getTransaction().begin();
        Student oldStudent=entityManager.find(Student.class,id);
        oldStudent.setFirstName(student.getFirstName());
        oldStudent.setLastName(student.getLastName());
        oldStudent.setEmail(student.getEmail());
        oldStudent.setPhoneNumber(student.getPhoneNumber());
         entityManager.persist(oldStudent);
         entityManager.getTransaction().commit();
         entityManager.close();

//
    }

    @Override
    public void delete(Long id) {

    entityManager.getTransaction().begin();
    entityManager.remove(entityManager.find(Student.class,id));
    entityManager.getTransaction().commit();
    entityManager.close();




    }

    //  2. Студентти курска кошкон озунчо методу болуусу керек

    @Override
    public void assignStudentToCourse(Long studentId, Long courseId) {

        EntityManager entityManager = DatabaseConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Student students1 = entityManager.find(Student.class, studentId);
        Course courses = entityManager.find(Course.class, courseId);
        students1.getCourses().add(courses);
        courses.getStudents().add(students1);
        entityManager.getTransaction().commit();
        entityManager.close();


    }

    @Override
    public List<Course> getStudentCourse(Long studentId) {
        EntityManager entityManager=DatabaseConfig.getEntityManager();
        Student student=entityManager.createQuery(
                "SELECT s FROM Student s LEFT JOIN FETCH s.courses WHERE s.id=:id",Student.class)
                .setParameter("id",studentId)
                .getSingleResult();
        return student.getCourses();
    }
}
