package in.learning.CRUDOperationBasics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication (exclude = {DataSourceAutoConfiguration.class}) // -> to make auto-configured beans not create an error
public class CrudOperationBasicsApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudOperationBasicsApplication.class, args);

	}

}
