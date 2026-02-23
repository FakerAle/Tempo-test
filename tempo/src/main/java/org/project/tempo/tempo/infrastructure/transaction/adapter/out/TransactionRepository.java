package org.project.tempo.tempo.infrastructure.transaction.adapter.out;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TransactionRepository extends CrudRepository<TransactionEntity, Integer> {

    List<TransactionEntity> findAll();

}
