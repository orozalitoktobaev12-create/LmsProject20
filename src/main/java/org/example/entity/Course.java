package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "courses")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Course {
    @Id
    @GeneratedValue( strategy = GenerationType.SEQUENCE,
            generator = "course_gen"
    )
    @SequenceGenerator
            (name = "course_gen",
                    sequenceName = "course_seq",
                    allocationSize = 1 )
    private Long id;
    private String title;
    private LocalDate date_of_start;
    private String  description;

    @ManyToMany(mappedBy = "courses")
    private List<Instructor> instructors;


    @ManyToMany
    @JoinTable(name = "student_courses",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id"))
    private List<Student> students;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Lesson> lessons;

    public Course(String title, LocalDate date_of_start, String description) {
        this.title = title;
        this.date_of_start = date_of_start;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", date_of_start=" + date_of_start +
                ", description='" + description + '\'' +
                '}';
    }
}
