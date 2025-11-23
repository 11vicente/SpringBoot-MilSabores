package cl.milsabores.milsabores.service;

import cl.milsabores.milsabores.dto.CreateOrderRequestDTO;
import cl.milsabores.milsabores.model.OrderEntity;
import java.util.List;

public interface OrderService {
    OrderEntity createOrder(String userEmail, CreateOrderRequestDTO dto);
    OrderEntity getById(Long id);
    List<OrderEntity> getByUserId(Long userId);
    OrderEntity updateStatus(Long id, String status);

    List<OrderEntity> getOrdersWithPermission(Long userId, String email);
}
