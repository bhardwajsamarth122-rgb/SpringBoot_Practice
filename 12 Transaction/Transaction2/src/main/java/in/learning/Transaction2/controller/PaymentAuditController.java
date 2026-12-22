package in.learning.Transaction2.controller;

import in.learning.Transaction2.service.PaymentAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment")
public class PaymentAuditController {

    @Autowired
    private PaymentAuditService paymentAuditSErvice;

}
