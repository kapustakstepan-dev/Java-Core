package org.example.centro.controller;

import org.example.centro.model.Student;
import org.example.centro.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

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
    @GetMapping("")
    public void getBy(){

    }

}
