package calogerorampanti.backender101_esercizio9.repositories;

import calogerorampanti.backender101_esercizio9.entities.Transaction;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@Repository
public class TransactionsNativeRepository {

    private final EntityManager entityManager;
    private final String createTransactionSql;
    private final String findLastFiveTransactionsSql;

    public TransactionsNativeRepository(
            EntityManager entityManager,
            @Value("classpath:sql/transactions/create_transaction.sql") Resource createTransactionSqlFile,
            @Value("classpath:sql/transactions/find_last_five_transactions.sql") Resource findLastFiveTransactionSqlFile
    ) throws IOException {
        this.entityManager = entityManager;
        this.createTransactionSql = createTransactionSqlFile.getContentAsString(StandardCharsets.UTF_8);
        this.findLastFiveTransactionsSql = findLastFiveTransactionSqlFile.getContentAsString(StandardCharsets.UTF_8);
    }

    @Transactional
    public Transaction save(Transaction transaction) {
        if(transaction.getTransactionId() == null) transaction.setTransactionId(UUID.randomUUID());

        entityManager.createNativeQuery(createTransactionSql)
                .setParameter("transaction_id", transaction.getTransactionId())
                .setParameter("account_id", transaction.getAccountId())
                .setParameter("amount", transaction.getAmount())
                .setParameter("balance_before_transaction", transaction.getBalanceBeforeTransaction())
                .setParameter("balance_after_transaction", transaction.getBalanceAfterTransaction())
                .setParameter("transaction_type", transaction.getTransactionType().name())
                .setParameter("performed_at", transaction.getPerformedAt())
                .executeUpdate();

        return transaction;
    }

    @SuppressWarnings("unchecked")
    public List<Transaction> findTop5ByAccountIdOrderByPerformedAtDesc(UUID accountId) {
        return entityManager.createNativeQuery(findLastFiveTransactionsSql, Transaction.class)
                .setParameter("account_id", accountId)
                .getResultList();
    }
}
