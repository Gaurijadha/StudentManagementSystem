package edu.j2ee.Sevices;

import edu.j2ee.DTO.StudentDTO;
import edu.j2ee.Entity.Student;

import java.util.List;

public interface StudentServices {

        Student addStudent(StudentDTO dto);

    List<Student> getAllStudent();
}
