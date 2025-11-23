package cl.milsabores.milsabores;

import cl.milsabores.milsabores.model.Product;
import cl.milsabores.milsabores.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader {

    private final ProductRepository productRepo;

    public DataLoader(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    @PostConstruct
    public void init() {
        if (productRepo.count() > 0) return; // ya cargados

        List<Product> products = Arrays.asList(
            Product.builder().title("Torta Cuadrada de Chocolate")
                .price(BigDecimal.valueOf(12000))
                .img("/img/pastel-chocolate-decadente-sinfonia-marron_632498-24549.jpg")
                .description("Delicia de chocolate")
                .category("tortas")
                .stock(10)
                .offer(false)
                .build(),

            Product.builder().title("Torta Cuadrada de Frutas")
                .price(BigDecimal.valueOf(11500))
                .img("/img/cuadrad de frutas.png")
                .description("Frutas frescas")
                .category("tortas")
                .stock(8)
                .offer(false)
                .build(),

            Product.builder().title("Mousse de Chocolate")
                .price(BigDecimal.valueOf(4500))
                .img("/img/mouseChoco.png")
                .description("Mousse ligero")
                .category("postres")
                .stock(20)
                .offer(false)
                .build(),

            Product.builder().title("Torta Circular de Manjar")
                .price(BigDecimal.valueOf(12500))
                .img("/img/tortaManjar.png")
                .description("Tradicional chilena con manjar y nueces.")
                .category("Tortas Circulares")
                .stock(6)
                .offer(false)
                .build(),

            Product.builder().title("Mousse de Chocolate")
                .price(BigDecimal.valueOf(4500))
                .img("/img/mouseChoco.png")
                .description("Postre cremoso hecho con chocolate de alta calidad.")
                .category("Postres Individuales")
                .stock(20)
                .offer(true)
                .build(),

            Product.builder().title("Tiramisú Clásico")
                .price(BigDecimal.valueOf(5500))
                .img("/img/tiramisu.png")
                .description("Capas de café, mascarpone y cacao.")
                .category("Postres Individuales")
                .stock(15)
                .offer(false)
                .build(),

            Product.builder().title("Torta Sin Azúcar de Naranja")
                .price(BigDecimal.valueOf(10500))
                .img("/img/TORTAnaranaja.png")
                .description("Ligera, deliciosa y endulzada naturalmente.")
                .category("Productos Sin Azúcar")
                .stock(7)
                .offer(false)
                .build(),

            Product.builder().title("Cheesecake Sin Azúcar")
                .price(BigDecimal.valueOf(8500))
                .img("/img/cheeseCakesSinAz.png")
                .description("Suave y cremoso, ideal para disfrutar sin culpa.")
                .category("Productos Sin Azúcar")
                .stock(9)
                .offer(false)
                .build(),

            Product.builder().title("Empanada de Manzana")
                .price(BigDecimal.valueOf(1800))
                .img("/img/emapanaanazanam.png")
                .description("Rellena de manzanas especiadas, perfecta para la merienda.")
                .category("Pastelería Tradicional")
                .stock(30)
                .offer(false)
                .build(),

            Product.builder().title("Tarta de Santiago")
                .price(BigDecimal.valueOf(7000))
                .img("/img/santiaago.png")
                .description("Tarta española con almendras, azúcar y huevos.")
                .category("Pastelería Tradicional")
                .stock(5)
                .offer(false)
                .build(),

            Product.builder().title("Brownie Sin Gluten")
                .price(BigDecimal.valueOf(3200))
                .img("/img/brownie (1).png")
                .description("Denso y delicioso, ideal para celíacos.")
                .category("Productos sin gluten")
                .stock(14)
                .offer(false)
                .build(),

            Product.builder().title("Pan Sin Gluten")
                .price(BigDecimal.valueOf(2500))
                .img("/img/singluten.png")
                .description("Suave y esponjoso, ideal para acompañar comidas.")
                .category("Productos sin gluten")
                .stock(10)
                .offer(false)
                .build(),

            Product.builder().title("Torta Vegana de Chocolate")
                .price(BigDecimal.valueOf(13000))
                .img("/img/tortaVChocolate.png")
                .description("Húmeda y deliciosa, sin productos animales.")
                .category("Productos Vegana")
                .stock(6)
                .offer(false)
                .build(),

            Product.builder().title("Galletas Veganas de Avena")
                .price(BigDecimal.valueOf(1800))
                .img("/img/galletasAvena.png")
                .description("Crujientes, sabrosas y saludables.")
                .category("Productos Vegana")
                .stock(25)
                .offer(false)
                .build(),

            Product.builder().title("Torta Especial de Cumpleaños")
                .price(BigDecimal.valueOf(45000))
                .img("/img/cumple.png")
                .description("Personalizable con decoraciones y mensajes únicos.")
                .category("Tortas Especiales")
                .stock(3)
                .offer(false)
                .build(),

            Product.builder().title("Torta Especial de Boda")
                .price(BigDecimal.valueOf(90000))
                .img("/img/boda.png")
                .description("Elegante y deliciosa, pensada para celebraciones únicas.")
                .category("Tortas Especiales")
                .stock(2)
                .offer(false)
                .build()
        );

        productRepo.saveAll(products);
        System.out.println("✔ Productos iniciales cargados en la base de datos.");
    }
}
