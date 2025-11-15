package ma.enset.ecommerceapplication;

import ma.enset.ecommerceapplication.entities.Customer;
import ma.enset.ecommerceapplication.respositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(CustomerRepository customerRepository){
		return args -> {
			customerRepository.save(Customer.builder()
					.name("Adil").email("adilmo@gmail.com").build());
			customerRepository.save(Customer.builder()
					.name("Ahmed").email("ahmedmo@gmail.com").build());
			customerRepository.save(Customer.builder()
					.name("saad").email("saad@gmail.com").build());

		};
	}
}
