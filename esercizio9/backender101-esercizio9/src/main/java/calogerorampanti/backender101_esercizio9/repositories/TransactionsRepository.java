package calogerorampanti.backender101_esercizio9.repositories;

import calogerorampanti.backender101_esercizio9.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionsRepository extends JpaRepository<Transaction, UUID> {

    @Query(
            value = "SELECT * FROM transactions WHERE account_id = :account_id ORDER BY performed_at DESC LIMIT 5",
            nativeQuery = true
    )
    List<Transaction> findTop5ByAccountIdOrderByPerformedAtDesc(@Param("account_id") UUID accountId);
}
