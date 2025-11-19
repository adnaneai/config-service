package ma.emsi.billingservice;

import ma.emsi.billingservice.entities.Bill;
import ma.emsi.billingservice.entities.ProductItem;
import ma.emsi.billingservice.feign.CustomerServiceRertClient;
import ma.emsi.billingservice.feign.InventoryServiceRestClient;
import ma.emsi.billingservice.repository.BillRepository;
import ma.emsi.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(
            BillRepository billRepository,
            ProductItemRepository productItemRepository,
            CustomerServiceRertClient customerServiceRertClient,
            InventoryServiceRestClient inventoryServiceRestClient) {
        return args -> {
            List<Long> customersIds = List.of(1L,2L,3L);
            List<Long>  productIds = List.of(1L,2L,3L);
            customersIds.forEach(customerId -> {
                Bill bill = new Bill();
                bill.setBillDate(new Date());
                bill.setCustomerId(customerId);
                billRepository.save(bill);
                productIds.forEach(productId -> {
                    ProductItem productItem = new ProductItem();
                    productItem.setProductId(productId);
                    productItem.setPrice((float) (1000*Math.random()*600));
                    productItem.setQuantity(1+new Random().nextInt(20));
                    productItem.setBill(bill);
                    productItemRepository.save(productItem);
                });
            });

        };
    }
}
