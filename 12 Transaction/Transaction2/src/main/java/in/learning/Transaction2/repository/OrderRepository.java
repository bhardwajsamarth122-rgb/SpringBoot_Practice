package in.learning.Transaction2.repository;

import in.learning.Transaction2.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
