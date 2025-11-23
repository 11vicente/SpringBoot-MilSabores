package cl.milsabores.milsabores.service.impl;

import cl.milsabores.milsabores.dto.CreateOrderRequestDTO;
import cl.milsabores.milsabores.model.OrderEntity;
import cl.milsabores.milsabores.model.OrderItem;
import cl.milsabores.milsabores.model.User;
import cl.milsabores.milsabores.repository.OrderRepository;
import cl.milsabores.milsabores.repository.UserRepository;
import cl.milsabores.milsabores.service.OrderService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final UserRepository userRepo;

    public OrderServiceImpl(OrderRepository orderRepo, UserRepository userRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
    }

    @Override
    public OrderEntity createOrder(String userEmail, CreateOrderRequestDTO dto) {
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado."));

        OrderEntity order = new OrderEntity();
        order.setUser(user);
        order.setTotal(dto.getTotal());
        order.setNote(dto.getNote());

        List<OrderItem> items = dto.getItems().stream().map(i -> {
            OrderItem it = new OrderItem();
            it.setProductId(i.getProductId());
            it.setName(i.getName());
            it.setQty(i.getQty());
            it.setPrice(i.getPrice());
            return it;
        }).collect(Collectors.toList());

        order.setItems(items);

        return orderRepo.save(order);
    }

    @Override
    public OrderEntity getById(Long id) {
        return orderRepo.findById(id).orElseThrow();
    }

    /**
     * Permite obtener órdenes con validación:
     *  - si es admin → ve todo
     *  - si es usuario normal → solo sus órdenes
     */
    @Override
public List<OrderEntity> getOrdersWithPermission(Long requestedUserId, String email) {

    if (email == null)
        throw new RuntimeException("No autenticado.");

    User user = userRepo.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    // ADMIN → puede ver cualquier usuario
    if (Boolean.TRUE.equals(user.getIsAdmin())) {
        return orderRepo.findByUserId(requestedUserId);
    }

    // Usuario normal → solo puede ver sus propias órdenes
    if (!user.getId().equals(requestedUserId)) {
        throw new RuntimeException("403 - No tienes permiso para ver estas órdenes");
    }

    return orderRepo.findByUserId(requestedUserId);
}

    @Override
    public OrderEntity updateStatus(Long id, String status) {
        OrderEntity o = orderRepo.findById(id).orElseThrow();
        o.setStatus(status);
        return orderRepo.save(o);
    }

    @Override
public List<OrderEntity> getByUserId(Long userId) {
    return orderRepo.findByUserId(userId);
}

}
