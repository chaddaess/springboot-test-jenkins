package com.chadda.firstProject.Student;


import org.springframework.stereotype.Service;

@Service
public class StudentMapper
{
    public Student toStudent(StudentDTO dto){
        return new Student(dto.name(),dto.lastname(),dto.age());
    }

    public StudentDTO toStudentDTO(Student student){
        return new StudentDTO(student.getName(),student.getLastName(),student.getAge());
    }
}
