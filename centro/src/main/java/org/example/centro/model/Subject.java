package org.example.centro.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column
    private int hours;

    @Column
    private int difficult;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_course")
    private Course course;


    public Subject(String name, int hours, int difficult, Course course) {
        this.name = name;
        this.hours = hours;
        this.difficult = difficult;
        this.course = course;
    }
}
