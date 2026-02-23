package org.project.tempo.tempo.infrastructure.transaction.adapter.out;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class TransactionRepositoryAdapter implements TransactionRepositoryPort {

    private final TransactionRepository repository;
    private final ObjectMapper objectMapper;

    @Override
    public Transaction save(Transaction transaction) {
        TransactionEntity entity = objectMapper.convertValue(transaction, TransactionEntity.class);
        return objectMapper.convertValue(repository.save(entity), Transaction.class);
    }

    @Override
    public Transaction findById(Integer id) {
        return repository.findById(id)
                .map(t -> objectMapper.convertValue(t, Transaction.class))
                .stream().iterator().next();
    }

    @Override
    public List<Transaction> findByAll() {
        return repository.findAll()
                .stream()
                .map(t -> objectMapper.convertValue(t, Transaction.class))
                .toList();
    }

    @Override
    public boolean isExist(Integer id) {
        return repository.existsById(id);
    }
}
