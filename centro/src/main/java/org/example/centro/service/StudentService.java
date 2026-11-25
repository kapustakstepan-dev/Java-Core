package org.example.centro.service;

import jakarta.transaction.Transactional;
import org.example.centro.model.Student;
import org.example.centro.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
@Transactional // gestionar solo commit
public class StudentService {
    //logica del negocio
    //dar de alta a un alumno
    @Autowired
    private StudentRepository repository;


    /*
    confirmo que no existe es email
    mando un mail de confirmacion de alta
    inserto el user al BD
     */

    public List<Student> getAll(){
        List<Student> studentList = repository.findAll();
        return studentList;
    }

    public Optional<Student> getById(Long id){
        //logica
        return repository.findById(id);

    }

    public Student add(Student student){
        /*Optional<Student> studentFind = repository.findByMail(student.getMail());
        if (!studentFind.isPresent()){
            return repository.save(student);
        } else {
            return  null;
        }

         */
        return repository.save(student);

    }

    public String  updateByMail(String mail, Student student){
        Optional<Student> studentOptional = repository.findByMail(mail);
        if (studentOptional.isPresent()){
            Student st = studentOptional.get();
            st.setAddress(student.getAddress());
            st.setPhone(student.getPhone());
            //update
            repository.save(st);
            return "Agregado correctamente";
        }
        return "No se puede agregar";

    }

    public String  updateById(Long id, Student student){
        Optional<Student> studentOptional = repository.findById(id);
        if (studentOptional.isPresent()){
            Student st = studentOptional.get();
            st.setAddress(student.getAddress());
            st.setPhone(student.getPhone());
            //update
            repository.save(st);
            return "Agregado correctamente";
        }
        return "No se puede agregar";

    }

    public int updateByAddress(String address, int phone){
        List<Student> list = repository.findByAddress(address);
        for (Student item : list ){
            item.setPhone(phone);
            repository.save(item);
        }
        return list.size();
    }

    public Optional<Student> getByMail(String mail){
        return repository.findByMail(mail);
    }


}
