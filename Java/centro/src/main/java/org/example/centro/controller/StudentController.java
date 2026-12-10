package org.example.centro.controller;

import org.example.centro.model.Student;
import org.example.centro.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping()
    public ResponseEntity<?> getAll(){
        List<Student> list = studentService.getAll();
        Map<String, Object> response = new HashMap<>();
        if (list.isEmpty()) {
            response.put("code", 2);
        } else {
            response.put("code", 1);
        }
        response.put("students", list);
        response.put("size", list.size());
        response.put("mensaje", "Lista obtenida correctamente");

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    //api/students/1
    @GetMapping("{id}")
    public ResponseEntity<?> getBy(@PathVariable Long id){
        Optional<Student> student = studentService.getById(id);
        Map<String, Object> response = new HashMap<>();
        if (student.isPresent()) {
            response.put("code", 1);
            response.put("data", student);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        response.put("code", 2);
        response.put("data", "sin usuario");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("byMail")
    public ResponseEntity<?> getByMail(@RequestParam String mail){

        Optional<Student> student = studentService.getByMail(mail);
        Map<String, Object> response = new HashMap<>();
        if (student.isPresent()) {
            response.put("code", 1);
            response.put("data", student);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        }
        response.put("code", 2);
        response.put("data", "sin usuario");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @PostMapping("add")
    public ResponseEntity<?> add(@RequestBody Student student){
        try {
            Student studentSel = studentService.add(student);

            return ResponseEntity.status(HttpStatus.CREATED).body(studentService.add(studentSel));
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(e.getMessage());

        }
/*
        if (studentSel == null){
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body("");

        }

 */
    }


    @PutMapping("update")
    public ResponseEntity<?> update(@RequestParam String mail, @RequestBody Student student){

        String message = studentService.updateByMail(mail,student);
        return ResponseEntity.ok(message);
    }


    @PutMapping("update/{address}")
    public ResponseEntity<?> update(@PathVariable String address, @RequestBody int phone){

        int size = studentService.updateByAddress(address, phone);
        return ResponseEntity.ok(size);
    }
}
