package org.example;

import org.example.config.DatabaseConfig;
import org.example.entity.Course;
import org.example.entity.Instructor;
import org.example.entity.Lesson;
import org.example.entity.Student;
import org.example.repository.LessonRepository;
import org.example.service.CourseService;
import org.example.service.InstructorService;
import org.example.service.LessonService;
import org.example.service.StudentService;
import org.example.service.serviceImpl.CourseServiceImpl;
import org.example.service.serviceImpl.InstructorServiceImpl;
import org.example.service.serviceImpl.LessonServiceImpl;
import org.example.service.serviceImpl.StudentServiceImpl;
import java.time.LocalDate;
import java.util.List;

public class App {
    public static void main( String[] args ) {

        CourseService courseService=new CourseServiceImpl();
        //CREATE
      //courseService.create(new Course("Немис тил ", LocalDate.of(2000,1,2),"JS тил"));
        //getById
     //  System.out.println(courseService.getById(2L));

        //getAll
     //  System.out.println(courseService.getAllCourse());

        // UPDATE
     //  courseService.update(2L, new Course("Ангил тил",LocalDate.of(2008,1,4),"Айти курс"));

        //DELETE
//        courseService.delete(2L);


    //    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");


      // InstructorService instructorService=new InstructorServiceImpl();
        //CREATE
    // instructorService.create(new Instructor("Atai","toktobaev","atai@gmail.com","500003514"));

        //getBID
//        System.out.println(instructorService.getById(1L));

        //getAll
//        System.out.println(instructorService.getAllInstructor());

        //UPDATE
//        instructorService.update(2L, new Instructor("Atai","Abduahadov","azamat@gmail.com","500003512"));

        //DELETE
//        instructorService.delete(2L);

//        instructorService.assingCourse(3L, 3L);

    //    System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~`");

       // LessonService lessonService=new LessonServiceImpl();
        //CREATE
     //lessonService.create(new Lesson("Java",LocalDate.of(2007,1,2),"Курс"));
//        lessonService.create(new Lesson("JS",LocalDate.of(2007,1,2),"Курс"));

        //getBID
//        System.out.println(lessonService.getById(1L));

        //getAll
//        System.out.println(lessonService.getAllLesson());

        //UPDATE
//        lessonService.update(1L,new Lesson("Kazak",LocalDate.of(2007,7,1),"Kurs"));

        //Delete
//        lessonService.delete(1L);

      //  System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

       // StudentService  studentService =new StudentServiceImpl();
      // studentService.create(new Student("Atai","toktobaev","munar@gmail.com","0500003514"));


        //getBID
//        System.out.println(studentService.getById(1L));


        //getAll
//        System.out.println(studentService.getAllStudent());


        // UPDATE
//        studentService.update(1L,new Student("Azamat","Abduahadov","azamat@gmail.com","011111111111"));

        //DELETE
//        studentService.delete(1L);--





     ///1  Инструкторду тузуп анан курска беруу керек
     //   instructorService.assignInstructorToCourse(1L ,1L);



      /// 2 - Студентти курска кошкон озунчо методу болуусу керек
    //studentService.assignStudentToCourse(1L,1L);


       /// 3- Курска инструкторду берген(assign) метод болсун
       // courseService.assignCourseToInstructor(1L,1L);



       /// 4- Сабак жуктоп жатканда кайсы курска тиешелуу экенин беришибиз керек
//        Lesson lesson=new Lesson();
//        lesson.setTitle("Many-yo-on");
//        lesson.setPublisherDate(LocalDate.of(2008,6,5));
//        lesson.setDescription("Cвяз");
//        lessonService.saveLesson(1L,lesson);




       ///5. Инструктордун бардык курстарын ала алышыбыз керек
      //  System.out.println(instructorService.getInstructorCourse(1L));




       ///6 - Курстун сабактарын, студенттерин чыгарган метод болсун
       // courseService.getCourseLessonAndStudent(1L);




      /// 7- Студенттин бардык курстарын дагы чыгара алышыбыз керек

       // System.out.println(studentService.getStudentCourse(1L));


    }
}