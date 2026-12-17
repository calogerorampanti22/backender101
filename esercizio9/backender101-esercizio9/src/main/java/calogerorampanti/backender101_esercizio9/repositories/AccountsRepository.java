package calogerorampanti.backender101_esercizio9.repositories;

import calogerorampanti.backender101_esercizio9.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AccountsRepository extends JpaRepository<Account, UUID> {
    List<Account> findAllByCustomerId(UUID customerId);
}
