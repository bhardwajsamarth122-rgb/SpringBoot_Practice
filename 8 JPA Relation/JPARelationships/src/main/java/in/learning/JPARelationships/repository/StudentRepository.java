package in.learning.JPARelationships.repository;

import in.learning.JPARelationships.dto.Student;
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
