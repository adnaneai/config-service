package ma.emsi.inventoryservice;

import ma.emsi.inventoryservice.entities.Product;
import ma.emsi.inventoryservice.repository.ProductRepository;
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
    CommandLineRunner init(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("Lait")
                    .price(4.0F)
                    .quantity(16).build());
            productRepository.save(Product.builder()
                    .name("Pain")
                    .price(1.2F)
                    .quantity(10).build());
            productRepository.save(Product.builder()
                    .name("Frommage")
                    .price(22.0F)
                    .quantity(3).build());
        };
    }
}
