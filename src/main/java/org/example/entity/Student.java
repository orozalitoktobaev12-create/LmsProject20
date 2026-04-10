package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import javax.naming.Name;
import java.util.List;

@Entity
@Table(name = "students")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Student {
    @Id

    @GeneratedValue( strategy = GenerationType.SEQUENCE,
            generator = "student_gen"
    )
    @SequenceGenerator
            (name = "student_gen",
                    sequenceName = "student_seq",
                    allocationSize = 1
            )
    private Long id;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    private String email;
    @Column(name = "phone_number")
    private  String phoneNumber;

    @ManyToMany(mappedBy ="students")
    private List<Course> courses;

    public Student(String firstName, String lastName, String email, String phoneNumber, List<Course> courses) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.courses = courses;
    }

    public Student(String firstName, String lastName, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
}
