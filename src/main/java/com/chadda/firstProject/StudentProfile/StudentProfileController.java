package com.chadda.firstProject.StudentProfile;

import com.chadda.firstProject.Student.Student;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentProfileController {
    private StudentProfileRepository studentProfileRepository;

    public StudentProfileController(StudentProfileRepository studentProfileRepository) {
        this.studentProfileRepository = studentProfileRepository;
    }

    @PostMapping("/profiles")
    public StudentProfileDTO addProfile(@RequestBody  StudentProfileDTO dto){
        var studentProfile=this.studentProfileRepository.save(toStudentProfile(dto));
        return toStudentProfileDTO(studentProfile);
    }

    public StudentProfile toStudentProfile(StudentProfileDTO dto){
        var studentProfile=new StudentProfile();
        var student=new Student();
        student.setId(dto.student_id());
        studentProfile.setBio(dto.bio());
        studentProfile.setStudent(student);
        return studentProfile;
    }

    public  StudentProfileDTO toStudentProfileDTO(StudentProfile sp){
        return new StudentProfileDTO(sp.getBio(),sp.getStudent().getId());
    }
}
