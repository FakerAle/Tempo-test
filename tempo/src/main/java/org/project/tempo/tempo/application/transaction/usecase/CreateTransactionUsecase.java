package org.project.tempo.tempo.application.transaction.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.util.InternalException;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.in.CreateTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.out.TransactionRepositoryPort;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateTransactionUsecase implements CreateTransactionPort {

    private final TransactionRepositoryPort gateway;

    public Transaction saveTransaction(Transaction transaction){
        try{
            return gateway.save(transaction);
        } catch (Exception e) {
            throw new InternalException("Ocurrio un error innesperado");
        }
    }
}
