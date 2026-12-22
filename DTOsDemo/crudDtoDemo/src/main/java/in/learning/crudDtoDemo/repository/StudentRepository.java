package in.learning.crudDtoDemo.repository;

import in.learning.crudDtoDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
