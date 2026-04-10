package org.example.repository;

import org.example.entity.Course;
import org.example.entity.Lesson;

import java.util.List;

public interface LessonRepository {
    void create(Lesson lesson);
    Lesson getById(Long id);
    List<Lesson> getAllLesson();
    void update(Long id,Lesson lesson);
    void delete(Long id);
    //  4. Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
    void saveLesson(Long courseId, Lesson lesson);


}
