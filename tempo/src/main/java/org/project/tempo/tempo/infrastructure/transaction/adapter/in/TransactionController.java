package org.project.tempo.tempo.infrastructure.transaction.adapter.in;


import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.project.tempo.tempo.domain.transaction.model.Transaction;
import org.project.tempo.tempo.domain.transaction.port.in.CreateTransactionPort;
import org.project.tempo.tempo.domain.transaction.port.in.GetTransactionsPort;
import org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto.ResponseDTO;
import org.project.tempo.tempo.infrastructure.transaction.adapter.in.dto.TransactionDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/transaction")
public class TransactionController {

    private final CreateTransactionPort createTransactionPort;
    private final GetTransactionsPort getTransactionsPort;
    private final ObjectMapper objectMapper;

    @PostMapping
    public ResponseEntity<Object> saveTransaction(@RequestBody @Valid TransactionDTO transactionDTO){
        Transaction transaction = objectMapper.convertValue(transactionDTO, Transaction.class);
        ResponseDTO responseDTO = new ResponseDTO(
                200,
                createTransactionPort.saveTransaction(transaction)
        );
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    public ResponseEntity<Object> getAllTransactions(){
        ResponseDTO responseDTO = new ResponseDTO(
                200,
                getTransactionsPort.findAllTransactions()
        );
        return ResponseEntity.ok(responseDTO);
    }


}
