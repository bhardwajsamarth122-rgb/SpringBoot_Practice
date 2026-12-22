package in.learning.JPARelationShips2.repository;

import in.learning.JPARelationShips2.dto.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    @PersistenceContext
    private  EntityManager manager;

    public void save(Student student) {
        manager.persist(student);
    }

}
