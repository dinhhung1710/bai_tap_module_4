package hungtd.example.calculate.repository;

import hungtd.example.calculate.entity.Operation;

import java.util.List;

public interface IOperationRepository {
    List<Operation> findAll();
    Operation findBySymbol(String symbol);
}
