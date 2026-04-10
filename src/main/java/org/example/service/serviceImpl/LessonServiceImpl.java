package org.example.service.serviceImpl;

import org.example.entity.Course;
import org.example.entity.Lesson;
import org.example.repository.InstructorRepository;
import org.example.repository.LessonRepository;
import org.example.repository.repositoryImpl.LessonRepositoryImpl;
import org.example.service.LessonService;

import java.util.List;

public class LessonServiceImpl implements LessonService {
    public  static LessonRepository lessonRepository=new LessonRepositoryImpl();

    @Override
    public void create(Lesson lesson) {

    lessonRepository.create(lesson);
    }

    @Override
    public Lesson getById(Long id) {


        return lessonRepository.getById(id) ;
    }

    @Override
    public List<Lesson> getAllLesson() {

        return    lessonRepository.getAllLesson();
    }

    @Override
    public void update(Long id,Lesson lesson) {
        lessonRepository.update(id,lesson);

    }

    @Override
    public void delete(Long id) {
        lessonRepository.delete(id);

    }
    //  4. Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
    @Override
    public void saveLesson(Long courseId, Lesson lesson) {
        lessonRepository.saveLesson(courseId,lesson);

    }
}
