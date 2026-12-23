package edu.j2ee.Repository;

import edu.j2ee.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRespository extends JpaRepository<Student,Integer> {
}
