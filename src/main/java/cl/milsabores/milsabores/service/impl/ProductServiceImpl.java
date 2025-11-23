package cl.milsabores.milsabores.service.impl;

import cl.milsabores.milsabores.model.Product;
import cl.milsabores.milsabores.repository.ProductRepository;
import cl.milsabores.milsabores.service.ProductService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repo;
    public ProductServiceImpl(ProductRepository repo) { this.repo = repo; }

    @Override
    public List<Product> listAll(String search, String category, Boolean offer) {
        if (search != null && !search.isEmpty()) return repo.search(search);
        if (category != null && !category.isEmpty()) return repo.findByCategory(category);
        if (offer != null && offer) return repo.findByOfferTrue();
        return repo.findAll();
    }

    @Override
    public Product getById(Long id) { return repo.findById(id).orElseThrow(); }

    @Override
    public Product create(Product p) { return repo.save(p); }

    @Override
    public Product update(Long id, Product updates) {
        Product p = repo.findById(id).orElseThrow();
        p.setTitle(updates.getTitle()); p.setDescription(updates.getDescription());
        p.setImg(updates.getImg()); p.setPrice(updates.getPrice()); p.setStock(updates.getStock());
        p.setOffer(updates.isOffer()); p.setCategory(updates.getCategory());
        return repo.save(p);
    }

    @Override
    public void delete(Long id) { repo.deleteById(id); }
}