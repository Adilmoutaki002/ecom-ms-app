package ma.enset.inventoryservice;

import ma.enset.inventoryservice.entities.Product;
import ma.enset.inventoryservice.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository){
		return args -> {

			productRepository.save(Product.builder()
							.name("Computer")
							.price(20000.00)
							.quantity(20)
					.build());
			productRepository.save(Product.builder()
					.name("Telephone")
					.price(3000.00)
					.quantity(15)
					.build());
			productRepository.save(Product.builder()
					.name("printer")
					.price(13000.00)
					.quantity(10)
					.build());
		};
	}
}
