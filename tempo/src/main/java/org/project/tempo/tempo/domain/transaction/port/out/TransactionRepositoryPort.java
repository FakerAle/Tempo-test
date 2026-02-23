package org.project.tempo.tempo.domain.transaction.port.out;

import org.project.tempo.tempo.domain.transaction.model.Transaction;

import java.util.List;

public interface TransactionRepositoryPort {

    Transaction save(Transaction transaction);

    Transaction findById(Integer id);

    List<Transaction> findByAll();

    boolean isExist(Integer id);

}
