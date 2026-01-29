package hungtd.example.sandwich.repository;

import hungtd.example.sandwich.entity.Condiment;

import java.util.List;

public interface ICondimentRepository {
    List<Condiment> findAll();
    Condiment findById(int id);
}
