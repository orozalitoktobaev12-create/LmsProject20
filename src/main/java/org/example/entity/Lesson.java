package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
@Entity
@Table(name = "lessons")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Lesson {
    @Id

    @GeneratedValue( strategy = GenerationType.SEQUENCE,
            generator = "lesson_gen"
    )
    @SequenceGenerator
            (name = "lesson_gen",
                    sequenceName = "lesson_seq",
                    allocationSize = 1
            )
    private Long id;
    private  String title;
    @Column(name = "publisher_date")
    private LocalDate publisherDate;
    private  String description;

    @ManyToOne
    private Course course;

    public Lesson(Long id, String title, LocalDate publisherDate, String description) {
        this.id = id;
        this.title = title;
        this.publisherDate = publisherDate;
        this.description = description;
    }

    public Lesson(String title, LocalDate publisherDate, String description) {
        this.title = title;
        this.publisherDate = publisherDate;
        this.description = description;

    }

    public Lesson(String title, LocalDate publisherDate, String description, Course course) {
        this.title = title;
        this.publisherDate = publisherDate;
        this.description = description;
        this.course = course;
    }
}
