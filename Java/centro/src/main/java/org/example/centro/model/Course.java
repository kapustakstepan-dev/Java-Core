package org.example.centro.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.PrintWriter;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column
    private double duration;

    @Column
    private double level;

    @Column
    private String acronym;

    @OneToOne(mappedBy = "course")
    private Teacher teacher;

    @OneToMany(mappedBy = "course")
    private List<Subject> subjectList;

    public Course(double duration, double level, String acronym, String name) {
        this.duration = duration;
        this.level = level;
        this.acronym = acronym;
        this.name = name;
    }
}
