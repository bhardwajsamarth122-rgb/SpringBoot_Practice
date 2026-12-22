package in.learning.SpringDataJPA.repository;

import in.learning.SpringDataJPA.dto.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;


public interface StudentRepository
        extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    @Query(value = """
            SELECT *
            FROM student
            WHERE email <> ?1
              AND name <> ?2
            """,
            nativeQuery = true
    )
    List<Student> findAllUnException(String email, String name);
}
