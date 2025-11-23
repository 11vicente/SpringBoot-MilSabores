package cl.milsabores.milsabores.service;

import cl.milsabores.milsabores.model.Product;
import java.util.List;

public interface ProductService {
    List<Product> listAll(String search, String category, Boolean offer);
    Product getById(Long id);
    Product create(Product p);
    Product update(Long id, Product updates);
    void delete(Long id);
}