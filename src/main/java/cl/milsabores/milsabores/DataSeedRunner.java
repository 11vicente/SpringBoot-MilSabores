package cl.milsabores.milsabores;

import cl.milsabores.milsabores.model.Product;
import cl.milsabores.milsabores.model.User;
import cl.milsabores.milsabores.repository.ProductRepository;
import cl.milsabores.milsabores.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataSeedRunner implements CommandLineRunner {
    private final ProductRepository productRepo;
    private final UserRepository userRepo;

    public DataSeedRunner(ProductRepository productRepo, UserRepository userRepo) {
        this.productRepo = productRepo; this.userRepo = userRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepo.count() == 0) {
            Product p1 = new Product(); p1.setTitle("Torta Especial de Cumpleaños"); p1.setPrice(new BigDecimal(45000)); p1.setImg("/img/cumple.png"); p1.setDescription("Personalizable"); p1.setStock(3); p1.setCategory("Tortas Especiales"); productRepo.save(p1);
            Product p2 = new Product(); p2.setTitle("Torta Especial de Boda"); p2.setPrice(new BigDecimal(90000)); p2.setImg("/img/boda.png"); p2.setDescription("Elegante"); p2.setStock(2); p2.setCategory("Tortas Especiales"); productRepo.save(p2);
        }
        if (userRepo.count() == 0) {
            User u = new User(); u.setNombre("Admin"); u.setEmail("admin@mil.com"); u.setPassword("admin123"); u.setIsAdmin(true); userRepo.save(u);
        }
    }
}