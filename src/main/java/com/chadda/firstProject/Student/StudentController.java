package com.chadda.firstProject.Student;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public List<StudentDTO> getStudents(){

        return this.studentService.getStudents();
    }

    @GetMapping("/students/{student_id}")
    public StudentDTO getStudent(
            @PathVariable("student_id") Integer studentId
    ){

        return this.studentService.findStudent(studentId);
    }

    @PostMapping("/students")
    public StudentDTO addStudent( @Valid @RequestBody StudentDTO studentDTO){
            return this.studentService.addStudent(studentDTO);
    }



}
