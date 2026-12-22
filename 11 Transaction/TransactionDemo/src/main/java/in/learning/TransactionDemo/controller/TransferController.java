package in.learning.TransactionDemo.controller;

import in.learning.TransactionDemo.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transfer")
public class TransferController {

    @Autowired
    private TransferService transferService;

    @PutMapping
    public ResponseEntity<String> transfer(
            @RequestParam Long from, @RequestParam Long to, @RequestParam BigDecimal amount
            ) throws Exception {
        transferService.transfer(from, to , amount);
        return ResponseEntity.ok("Money Transferred");
    }
}
