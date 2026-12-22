package in.learning.TransactionDemo.service;

import in.learning.TransactionDemo.entity.Account;
import in.learning.TransactionDemo.entity.TransferRecord;
import in.learning.TransactionDemo.repository.AccountRepository;
import in.learning.TransactionDemo.repository.TransferRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class TransferService {

    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private TransferRepository transferRepository;

    @Transactional
    public void transfer
            (Long fromAccountId, Long toAccountId, BigDecimal amount) throws Exception {
        Account fromAccount = accountRepository.findById(fromAccountId)
                .orElseThrow(() -> new RuntimeException("User Not Found!"));

        Account toAccount = accountRepository.findById(toAccountId)
                .orElseThrow(() -> new RuntimeException("User Not Found!"));

        fromAccount.debitedAccount(amount);
        toAccount.creditAccount(amount);
        transferRepository.save(
                new TransferRecord(fromAccountId, toAccountId, amount, LocalDateTime.now())
        );
        // When we throw Runtime Exception the transaction get RollBack!
        // throw new RuntimeException("Error Occurred");
    }

}
