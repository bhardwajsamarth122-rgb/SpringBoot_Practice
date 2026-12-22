package in.learning.Transaction2.service;

import in.learning.Transaction2.entity.Order;
import in.learning.Transaction2.entity.PaymentAudit;
import in.learning.Transaction2.repository.PaymentAuditRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentAuditService {

    @Autowired
    private PaymentAuditRepository paymentAuditRepository;

    @Transactional(
            /*
              If transaction exist --> use it
              else --> Create New !
            */
            propagation = Propagation.REQUIRED

            /*
              If transaction exist --> Create new!
              else --> Create New !
            */
//            propagation = Propagation.REQUIRES_NEW

            /*
              If transaction exist --> Use it
              else --> Run without Transaction
            */
//            propagation = Propagation.SUPPORTS

            /*
              If transaction exist --> Use It
              else --> Throw and Exception
            */
//            propagation = Propagation.MANDATORY
    )
    public void audit(Order order) {
        PaymentAudit paymentAudit = new PaymentAudit();
        paymentAudit.setOrderId(order.getId());
        paymentAudit.setAmount(order.getAmount());
        paymentAudit.setSuccess(true);

        paymentAuditRepository.save(paymentAudit);
    }

}
