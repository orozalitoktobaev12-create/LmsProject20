package org.example.repository.repositoryImpl;

import jakarta.persistence.EntityManager;
import org.example.config.DatabaseConfig;
import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.entity.Lesson;
import org.example.repository.LessonRepository;

import java.util.List;

public class LessonRepositoryImpl  implements LessonRepository {
    private final EntityManager entityManager= DatabaseConfig.getEntityManager();
    @Override
    public void create(Lesson lesson) {
        entityManager.getTransaction().begin();
        entityManager.persist(lesson);
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    @Override
    public Lesson getById(Long id) {
         entityManager.getTransaction().begin();
        Lesson  lesson=entityManager.find(Lesson.class,id);
        entityManager.getTransaction().commit();

        return  lesson;
    }

    @Override
    public List<Lesson> getAllLesson() {
         entityManager.getTransaction().begin();
         List<Lesson> lessons=entityManager.createQuery("select a from  Lesson a", Lesson.class).getResultList();
         entityManager.getTransaction().commit();

        return    lessons;
    }

    @Override
    public void update(Long id, Lesson lesson) {

        entityManager.getTransaction().begin();
        Lesson oldlesson=entityManager.find(Lesson.class,id);
        oldlesson. setTitle(lesson.getTitle());
        oldlesson.setPublisherDate(lesson.getPublisherDate());
        oldlesson.setDescription(lesson.getDescription());
        entityManager.persist(oldlesson);
        entityManager.getTransaction().commit();
        entityManager.close();


    }

    @Override
    public void delete(Long id) {
        entityManager.getTransaction().begin();
        entityManager.remove(entityManager.find(Lesson.class,id));
        entityManager.getTransaction().commit();
        entityManager.close();

    }

    //  4. Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек

    @Override
    public void saveLesson(Long courseId, Lesson lesson) {

        EntityManager entityManager = DatabaseConfig.getEntityManager();
        entityManager.getTransaction().begin();
        Course course = entityManager.find(Course.class, courseId);
        lesson.setCourse(course);
        entityManager.persist(lesson);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
}
