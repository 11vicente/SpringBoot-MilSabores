package cl.milsabores.milsabores.controller;

import cl.milsabores.milsabores.dto.CreateOrderRequestDTO;
import cl.milsabores.milsabores.model.OrderEntity;
import cl.milsabores.milsabores.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Órdenes", description = "Creación y administración de boletas de compra")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // =============================
    //        CREAR ORDEN
    // =============================

    @Operation(
            summary = "Crear una nueva orden",
            description = "El usuario debe estar autenticado. La orden queda en estado 'pendiente'."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Orden creada",
                    content = @Content(
                            schema = @Schema(implementation = OrderEntity.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "total": 15990,
                                      "note": "Llamar antes de entregar",
                                      "items": [
                                        {
                                          "productId": 3,
                                          "name": "Torta Tres Leches",
                                          "price": 12990,
                                          "qty": 1
                                        }
                                      ]
                                    }
                                    """)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado")
    })
    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public OrderEntity create(@RequestBody CreateOrderRequestDTO dto, Authentication auth) {
        return orderService.createOrder(auth.getName(), dto);
    }

    // =============================
    //    OBTENER ORDEN POR ID
    // =============================

    @Operation(summary = "Obtener orden por ID")
    @ApiResponse(responseCode = "200", description = "Orden encontrada")
    @PreAuthorize("hasRole('ADMIN') or @securityService.isOrderOwner(#id, authentication)")
    @GetMapping("/{id}")
    public OrderEntity getById(@PathVariable Long id) {
        return orderService.getById(id);
    }

    // =============================
    //   OBTENER ÓRDENES DE USUARIO
    // =============================

    @Operation(summary = "Listar órdenes por usuario")
    @ApiResponse(responseCode = "200", description = "Listado de órdenes del usuario")
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/user/{userId}")
    public List<OrderEntity> getByUser(
            @PathVariable Long userId,
            Authentication auth
    ){
        return orderService.getOrdersWithPermission(userId, auth.getName());
    }

    // =============================
    //   ACTUALIZAR ESTADO (ADMIN)
    // =============================

    @Operation(
            summary = "Actualizar estado de una orden",
            description = "Estados válidos: pendiente, procesando, enviado, completado, cancelado"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Estado actualizado"),
            @ApiResponse(responseCode = "403", description = "Solo administrador puede actualizar estados")
    })
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/status")
    public OrderEntity updateStatus(@PathVariable Long id, @RequestBody String status) {
        return orderService.updateStatus(id, status);
    }
}
