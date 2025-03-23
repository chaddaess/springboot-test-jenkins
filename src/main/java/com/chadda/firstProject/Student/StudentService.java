package com.chadda.firstProject.Student;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private  StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository ,StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper=studentMapper;
    }

    public List<StudentDTO> getStudents(){
        return this.studentRepository.findAll()
                .stream()
                .map(studentMapper::toStudentDTO)
                .collect(Collectors.toList());
    }

    public StudentDTO addStudent(StudentDTO studentDTO){
        var student=this.studentRepository.save(this.studentMapper.toStudent(studentDTO));
        return this.studentMapper.toStudentDTO(student);
    }

    public StudentDTO findStudent(Integer id){
        return this.studentRepository
                .findById(id)
                .map(studentMapper::toStudentDTO)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "student of id "+id+" does not exist"

        ));
    }
}
