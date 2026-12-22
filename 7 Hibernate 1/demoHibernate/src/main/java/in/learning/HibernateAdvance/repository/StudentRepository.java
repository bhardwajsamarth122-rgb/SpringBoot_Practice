package in.learning.HibernateAdvance.repository;

import in.learning.HibernateAdvance.dto.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    private final Logger log  = LoggerFactory.getLogger(StudentRepository.class);

    @PersistenceContext
    private EntityManager manager;

    public void save(Student student) {
        log.info("Persist Query is going to be executed for : {}", student.getName());
        manager.persist(student);
        log.info("Persist Query is been executed");
    }

    public Student findById(long id) {
        log.info("Find Query is going to be executed for id : {}", id);
        Student s1 =  manager.find(Student.class, id);
//        yeh run hua to fir updates nhi honge kyuki persistence contxt se s1 hat jayega
//        manager.detach(s1);
//        log.info(" Student is been detached");
        log.info("Find Query is been executed");
        return s1;
    }

    public void delete(Student student) {
        manager.remove(student);
    }

}
