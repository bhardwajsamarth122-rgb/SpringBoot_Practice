package in.learning.demoHibernate.repository;

import in.learning.demoHibernate.dto.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    @PersistenceContext
    private EntityManager manager;

    public void save(Student student) {
         manager.persist(student);
    }

    public Student findById(long id) {
        return manager.find(Student.class, id);
    }

    public void delete(Student student) {
        manager.remove(student);
    }

}


