package hungtd.example.spring.service;

import hungtd.example.spring.entity.Category;

import java.util.List;

public interface ICategoryService {
    List<Category>findAll();
    Category findById(int id);
}
