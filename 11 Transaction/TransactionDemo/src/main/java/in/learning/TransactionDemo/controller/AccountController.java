package in.learning.TransactionDemo.controller;

import in.learning.TransactionDemo.entity.Account;
import in.learning.TransactionDemo.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public ResponseEntity<String> addAccount(
            @RequestBody Account account
    ) {
        accountService.addAccount(account);
        return ResponseEntity.ok("Account Saved");
    }

}
