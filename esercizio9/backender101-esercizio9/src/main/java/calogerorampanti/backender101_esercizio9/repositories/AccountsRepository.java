package calogerorampanti.backender101_esercizio9.repositories;

import calogerorampanti.backender101_esercizio9.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AccountsRepository extends JpaRepository<Account, UUID> {

    @Query(
            value = "SELECT * FROM accounts WHERE customer_id = :customer_id",
            nativeQuery = true
    )
    List<Account> findAllByCustomerId(@Param("customer_id") UUID customerId);
}
