package cl.milsabores.milsabores.service.impl;

import cl.milsabores.milsabores.dto.CreateOrderRequestDTO;
import cl.milsabores.milsabores.dto.OrderItemDTO;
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
        User user = userRepo.findByEmail(userEmail).orElseThrow();
        OrderEntity order = new OrderEntity();
        order.setUser(user);
        order.setTotal(dto.getTotal());
        order.setNote(dto.getNote());
        List<OrderItem> items = dto.getItems().stream().map(i -> {
            OrderItem it = new OrderItem();
            it.setProductId(i.getProductId()); it.setName(i.getName()); it.setQty(i.getQty()); it.setPrice(i.getPrice());
            return it;
        }).collect(Collectors.toList());
        order.setItems(items);
        return orderRepo.save(order);
    }

    @Override
    public OrderEntity getById(Long id) { return orderRepo.findById(id).orElseThrow(); }

    @Override
    public List<OrderEntity> getByUserId(Long userId) { return orderRepo.findByUserId(userId); }

    @Override
    public OrderEntity updateStatus(Long id, String status) {
        OrderEntity o = orderRepo.findById(id).orElseThrow();
        o.setStatus(status);
        return orderRepo.save(o);
    }
}