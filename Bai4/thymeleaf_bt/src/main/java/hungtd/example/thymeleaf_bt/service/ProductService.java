package hungtd.example.thymeleaf_bt.service;

import hungtd.example.thymeleaf_bt.entity.Product;
import hungtd.example.thymeleaf_bt.repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductService implements IProductService{
    @Autowired
    private IProductRepository productRepository;

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public void save(Product product) {
        productRepository.save(product);
    }

    @Override
    public void update(Long id, Product product) {
        productRepository.update(id, product);
    }

}
