package cl.milsabores.milsabores.controller;

import cl.milsabores.milsabores.dto.CreateOrderRequestDTO;
import cl.milsabores.milsabores.model.OrderEntity;
import cl.milsabores.milsabores.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @PostMapping
    public OrderEntity create(@RequestBody CreateOrderRequestDTO dto, Authentication auth) {
        String email = auth.getName();
        return orderService.createOrder(email, dto);
    }

    @GetMapping("/{id}")
    public OrderEntity get(@PathVariable Long id) { return orderService.getById(id); }

    @GetMapping("/user/{userId}")
    public List<OrderEntity> getByUser(@PathVariable Long userId) { return orderService.getByUserId(userId); }

    @PutMapping("/{id}/status")
    public OrderEntity updateStatus(@PathVariable Long id, @RequestBody String status) { return orderService.updateStatus(id, status); }
}