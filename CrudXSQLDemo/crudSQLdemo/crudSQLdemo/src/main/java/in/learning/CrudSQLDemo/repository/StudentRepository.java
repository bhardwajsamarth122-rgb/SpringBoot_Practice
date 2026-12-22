package in.learning.CrudSQLDemo.repository;

import in.learning.CrudSQLDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository                                           // entity, primaryKey
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);
    Optional<Student> findByIdAndDeletedIsFalse(Long id);
   List<Student> findAllByDeletedFalse();
}
