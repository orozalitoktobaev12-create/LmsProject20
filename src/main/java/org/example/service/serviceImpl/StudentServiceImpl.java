package org.example.service.serviceImpl;

import org.example.entity.Course;
import org.example.entity.Student;
import org.example.repository.StudentRepository;
import org.example.repository.repositoryImpl.StudentRepositoryImpl;
import org.example.service.StudentService;

import java.util.List;

public class StudentServiceImpl implements StudentService {
    public  static StudentRepository  studentRepository=new StudentRepositoryImpl();
    @Override
    public void create(Student student) {

        studentRepository.create(student);

    }

    @Override
    public Student getById(Long id) {

        return  studentRepository.getById(id);
    }

    @Override
    public List<Student> getAllStudent() {

        return  studentRepository.getAllStudent();
    }

    @Override
    public void update(Long id, Student student) {
        studentRepository.update(id,student);

    }

    @Override
    public void delete(Long id) {

        studentRepository.delete(id);

    }

    @Override
    public void assignStudentToCourse(Long studentId, Long courseId) {
        studentRepository.assignStudentToCourse(studentId,courseId);
    }

    @Override
    public List<Course> getStudentCourse(Long studentId) {

        return   studentRepository.getStudentCourse(studentId);
    }
}
