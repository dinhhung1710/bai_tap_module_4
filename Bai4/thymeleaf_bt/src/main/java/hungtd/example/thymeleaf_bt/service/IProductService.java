package hungtd.example.thymeleaf_bt.service;

import hungtd.example.thymeleaf_bt.entity.Product;

import java.util.List;

public interface IProductService {
    List<Product> findAll();
    Product findById(Long id);
    void save(Product product);
    void update(Long id, Product product);
}
