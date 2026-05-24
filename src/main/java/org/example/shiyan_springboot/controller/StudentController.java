package org.example.shiyan_springboot.controller;

import org.example.shiyan_springboot.model.Student;
import org.example.shiyan_springboot.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/student")
    public Student getStudent() {
        return studentService.getStudent();
    }
}