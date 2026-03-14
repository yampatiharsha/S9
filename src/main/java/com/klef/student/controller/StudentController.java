package com.klef.student.controller;

import org.springframework.web.bind.annotation.*;

import com.klef.student.exception.InvalidInputException;
import com.klef.student.exception.StudentNotFoundException;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public String getStudent(@PathVariable int id) {

        if(id <= 0)
            throw new InvalidInputException("Student ID must be positive");

        if(id > 5)
            throw new StudentNotFoundException("Student with ID " + id + " not found");

        return "Student details for ID: " + id;
    }
}