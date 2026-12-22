package in.learning.JPARelationShips2.repository;

import in.learning.JPARelationShips2.model.Department;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {

    @PersistenceContext
    private EntityManager manager;

    public void create(Department department) {
        manager.persist(department);
    }

    public Department findById(Long id){
        return manager.find(Department.class, id);
    }
}
