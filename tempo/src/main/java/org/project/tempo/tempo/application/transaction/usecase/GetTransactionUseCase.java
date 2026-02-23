package org.project.tempo.tempo.application.transaction.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.in.GetTransactionsPort;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class GetTransactionUseCase implements GetTransactionsPort {

    private final TransactionRepositoryPort gateway;

    public List<Transaction> findAllTransactions(){
        return gateway.findByAll();
    }

}
