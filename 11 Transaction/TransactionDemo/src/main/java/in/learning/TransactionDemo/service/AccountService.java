package in.learning.TransactionDemo.service;

import in.learning.TransactionDemo.entity.Account;
import in.learning.TransactionDemo.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Transactional
    public void addAccount(Account account) {
        accountRepository.save(account);
    }
}
