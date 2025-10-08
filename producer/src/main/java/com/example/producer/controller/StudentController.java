package com.example.producer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.producer.service.StudentProducerService;

@RestController
@RequestMapping("/producer")
public class StudentController {
    private final StudentProducerService studentService;

    public StudentController(StudentProducerService studentService){
        this.studentService = studentService;
    }

    @GetMapping("/student/{id}")
    public String getStudentById(@PathVariable int id){
        studentService.sendMessagetoTopic(id);
        return "Triggered topic message";
    }
}
