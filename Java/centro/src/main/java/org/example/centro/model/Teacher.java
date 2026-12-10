package org.example.centro.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "teachers")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 255)
    private String surname;

    @Column(nullable = false, length = 255, unique = true)
    private String mail;

    @Column
    private int phone;
    @Column
    private String studies;

    @Column
    private double salary;

    @OneToOne
    @JoinColumn(name = "id_course")
    private Course course;

    public Teacher(String name, String surname, String mail, String studies, double salary, int phone) {
        this.name = name;
        this.surname = surname;
        this.mail = mail;
        this.studies = studies;
        this.salary = salary;
        this.phone = phone;
    }
}
