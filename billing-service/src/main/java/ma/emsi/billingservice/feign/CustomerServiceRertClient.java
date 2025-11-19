package ma.emsi.billingservice.feign;

import ma.emsi.billingservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerServiceRertClient {
    @GetMapping("/customers/{id}")
    public Customer findCustomerById(@PathVariable("id") Long customerId);
}
