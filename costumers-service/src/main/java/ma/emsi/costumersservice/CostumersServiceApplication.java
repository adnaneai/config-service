package ma.emsi.costumersservice;

import ma.emsi.costumersservice.entities.Costumer;
import ma.emsi.costumersservice.repository.CostumerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CostumersServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CostumersServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(CostumerRepository costumerRepository) {
        return args -> {
          costumerRepository.save(Costumer.builder()
                  .name("Adnane")
                  .email("adnane@gmail.com")
                  .build());
            costumerRepository.save(Costumer.builder()
                    .name("Ayman")
                    .email("ayman@gmail.com")
                    .build());
        };
    }
}
