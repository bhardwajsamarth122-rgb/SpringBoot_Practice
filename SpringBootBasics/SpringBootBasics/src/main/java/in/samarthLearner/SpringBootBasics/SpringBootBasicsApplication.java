package in.samarthLearner.SpringBootBasics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootBasicsApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootBasicsApplication.class, args);

		PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);
		System.out.println(paymentGateway.getType());


	}

}
