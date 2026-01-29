package hungtd.example.sandwich.service;

import hungtd.example.sandwich.entity.Condiment;
import hungtd.example.sandwich.repository.ICondimentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CondimentService implements ICondimentService{
    @Autowired
    private ICondimentRepository repository;

    @Override
    public List<Condiment> getAll() {
        return repository.findAll();
    }

    @Override
    public Condiment getById(int id) {
        return repository.findById(id);
    }
}
