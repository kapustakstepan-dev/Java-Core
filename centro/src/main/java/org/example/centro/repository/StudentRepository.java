package org.example.centro.repository;

import org.example.centro.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    //creo la firma de los metodos que quiero contra db

    Optional<Student> findByMail(String mail);
    List<Student> findByAddress(String address);
}
