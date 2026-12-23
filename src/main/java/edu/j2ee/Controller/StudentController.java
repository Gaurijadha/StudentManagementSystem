
package edu.j2ee.Controller;

import edu.j2ee.DTO.StudentDTO;
import edu.j2ee.Entity.Student;
import edu.j2ee.Sevices.StudentServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:63342") //fronted
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentServices service;
    public StudentController(StudentServices service) {
        this.service = service;
    }

    @PostMapping
    public Student addStudent(@RequestBody StudentDTO dto) {
        return service.addStudent(dto);
    }

    @GetMapping
    public List<Student> getAllStudent() {
        return service.getAllStudent();
    }
}
