package in.learning.Transaction2.controller;

import in.learning.Transaction2.entity.Order;
import in.learning.Transaction2.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<String> placeOrder(
            @RequestBody Order order
    ) {
        orderService.placeOrder(order);
        return ResponseEntity.ok("Done");
    }


}
