package org.example.service.serviceImpl;

import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.repository.InstructorRepository;
import org.example.repository.repositoryImpl.InstructorRepositoryImpl;
import org.example.service.InstructorService;

import java.util.List;

public class InstructorServiceImpl  implements InstructorService {
    public static InstructorRepository instructorRepository = new InstructorRepositoryImpl();

    @Override
    public void create(Instructor instructor) {

        instructorRepository.create(instructor);


    }

    @Override
    public Instructor getById(Long id) {


        return instructorRepository.getById(id);
    }

    @Override
    public List<Instructor> getAllInstructor() {

        return instructorRepository.getAllInstructor();
    }

    @Override
    public void update(Long id, Instructor instructor) {
        instructorRepository.update(id, instructor);

    }

    @Override
    public void delete(Long id) {
        instructorRepository.delete(id);

    }
    //  1.Инструкторду тузуп анан курска беруу керек
    @Override
    public void assignInstructorToCourse(Long instructorId, Long courseId) {
        instructorRepository.assingCourse(instructorId,courseId);

    }
    //  5.Инструктордун бардык курстарын ала алышыбыз керек
    @Override
    public List<Course> getInstructorCourse(Long instructorId) {
        return instructorRepository.getInstructorCourses(instructorId);

    }


}



