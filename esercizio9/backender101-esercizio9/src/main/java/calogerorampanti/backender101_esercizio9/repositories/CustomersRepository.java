package calogerorampanti.backender101_esercizio9.repositories;

import calogerorampanti.backender101_esercizio9.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CustomersRepository extends JpaRepository<Customer, UUID> {

    @Query(
            value = "SELECT EXISTS (SELECT 1 FROM customers WHERE tax_id = :tax_id)",
            nativeQuery = true
    )
    boolean existsByTaxId(@Param("tax_id") String taxId);
}
