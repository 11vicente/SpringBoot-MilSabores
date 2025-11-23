package cl.milsabores.milsabores.repository;

import cl.milsabores.milsabores.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
    List<Product> findByOfferTrue();

    @Query("select p from Product p where lower(p.title) like lower(concat('%',:q,'%')) or lower(p.description) like lower(concat('%',:q,'%'))")
    List<Product> search(@Param("q") String q);
}