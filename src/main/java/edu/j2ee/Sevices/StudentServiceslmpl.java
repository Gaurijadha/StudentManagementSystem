package edu.j2ee.Sevices;

import edu.j2ee.DTO.StudentDTO;
import edu.j2ee.Entity.Student;
import edu.j2ee.Repository.StudentRespository;
import edu.j2ee.Repository.StudentRespository;
import edu.j2ee.Sevices.StudentServices;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentServiceslmpl implements StudentServices {
    private  StudentRespository respository;
    public StudentServiceslmpl(StudentRespository repository) {
        this.respository= repository;
    }
    @Override
    public Student addStudent(StudentDTO dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setRollno(dto.getRollno());
        student.setAge(dto.getAge());
        return respository.save(student);
    }
    @Override
    public List<Student> getAllStudent() {
        return respository.findAll();
    }
}