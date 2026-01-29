package hungtd.example.sandwich.service;

import hungtd.example.sandwich.entity.Condiment;

import java.util.List;

public interface ICondimentService {
    List<Condiment> getAll();
    Condiment getById(int id);
}
