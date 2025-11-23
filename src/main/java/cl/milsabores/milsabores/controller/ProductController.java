package cl.milsabores.milsabores.controller;

import cl.milsabores.milsabores.model.Product;
import cl.milsabores.milsabores.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "Gestión de productos de la pastelería")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // ============================================================
    // LISTAR TODOS
    // ============================================================
    @Operation(
            summary = "Listar productos",
            description = "Devuelve todos los productos disponibles, opcionalmente filtrados por categoría u oferta.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Productos obtenidos correctamente",
                            content = @Content(
                                    mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = Product.class))
                            )
                    )
            }
    )
    @GetMapping
    public ResponseEntity<List<Product>> list(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean offer
    ) {
        return ResponseEntity.ok(service.listAll(search, category, offer));
    }

    // ============================================================
    // OBTENER POR ID
    // ============================================================
    @Operation(
            summary = "Obtener producto por ID",
            description = "Devuelve un producto según su ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Producto encontrado",
                            content = @Content(schema = @Schema(implementation = Product.class))),
                    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        Product p = service.getById(id);
        return (p != null)
                ? ResponseEntity.ok(p)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // ============================================================
    // CREAR PRODUCTO
    // ============================================================
    @Operation(
            summary = "Crear un producto",
            description = "Crea un nuevo producto en la base de datos.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "Ejemplo de producto",
                                            value = """
                                            {
                                                "title": "Torta Especial Premium",
                                                "price": 15900,
                                                "img": "/img/tortaEspecial.png",
                                                "description": "Torta premium de 3 capas con frutos rojos",
                                                "category": "Tortas Especiales",
                                                "stock": 5,
                                                "offer": false
                                            }
                                            """
                                    )
                            }
                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "201", description = "Producto creado exitosamente"),
                    @ApiResponse(responseCode = "400", description = "Datos inválidos")
            }
    )
    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product p) {
        Product created = service.create(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ============================================================
    // ACTUALIZAR PRODUCTO
    // ============================================================
    @Operation(
            summary = "Actualizar producto",
            description = "Modifica un producto existente.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Producto actualizado",
                            content = @Content(schema = @Schema(implementation = Product.class))),
                    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
            }
    )
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product updates) {
        Product updated = service.update(id, updates);
        if (updated == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        return ResponseEntity.ok(updated);
    }

    // ============================================================
    // ELIMINAR PRODUCTO
    // ============================================================
    @Operation(
            summary = "Eliminar producto",
            description = "Elimina un producto existente por ID.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Producto eliminado"),
                    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        // service.delete(id) returns void, so call it and return 204 No Content.
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
