package com.chadda.firstProject.Student;

import com.chadda.firstProject.Student.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {

}
