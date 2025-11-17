package ma.emsi.costumersservice.repository;

import ma.emsi.costumersservice.entities.Costumer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface CostumerRepository extends JpaRepository<Costumer, Long> {
}
