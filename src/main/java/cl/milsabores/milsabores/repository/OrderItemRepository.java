package cl.milsabores.milsabores.repository;

import cl.milsabores.milsabores.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}