package calogerorampanti.backender101_esercizio9.repositories;

import calogerorampanti.backender101_esercizio9.entities.Account;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AccountsNativeRepository {
    private final EntityManager entityManager;
    private final String findAllByCustomerIdSql;
    private final String findByAccountIdSql;
    private final String createAccountSql;
    private final String updateAccountBalanceSql;

    public AccountsNativeRepository(
            EntityManager entityManager,
            @Value("classpath:sql/accounts/find_all_by_customer_id.sql") Resource findAllByCustomerIdSqlFile,
            @Value("classpath:sql/accounts/find_by_account_id.sql") Resource findByAccountIdSqlFile,
            @Value("classpath:sql/accounts/create_account.sql") Resource createAccountSqlFile,
            @Value("classpath:sql/accounts/update_account_balance.sql") Resource updateAccountBalanceSqlFile
    ) throws IOException {
        this.entityManager = entityManager;
        this.findAllByCustomerIdSql = findAllByCustomerIdSqlFile.getContentAsString(StandardCharsets.UTF_8);
        this.findByAccountIdSql = findByAccountIdSqlFile.getContentAsString(StandardCharsets.UTF_8);
        this.createAccountSql = createAccountSqlFile.getContentAsString(StandardCharsets.UTF_8);
        this.updateAccountBalanceSql = updateAccountBalanceSqlFile.getContentAsString(StandardCharsets.UTF_8);
    }

    @SuppressWarnings("unchecked")
    public List<Account> findAllByCustomerId(UUID customerId) {
        return entityManager.createNativeQuery(findAllByCustomerIdSql, Account.class)
                .setParameter("customer_id", customerId)
                .getResultList();
    }

    public Optional<Account> findById(UUID accountId) {
        Account account = (Account) entityManager.createNativeQuery(findByAccountIdSql, Account.class)
                .setParameter("account_id", accountId)
                .getSingleResultOrNull();

        return Optional.ofNullable(account);
    }

    @Transactional
    public Account save(Account account) {
        if (account.getAccountId() == null) {
            account.setAccountId(UUID.randomUUID());
        }

        entityManager.createNativeQuery(createAccountSql)
                .setParameter("account_id", account.getAccountId())
                .setParameter("customer_id", account.getCustomerId())
                .setParameter("iban", account.getIban())
                .setParameter("balance", account.getBalance())
                .setParameter("created_at", account.getCreatedAt())
                .executeUpdate();

        return account;
    }

    public void updateBalance(UUID accountId, BigDecimal newBalance) {
        entityManager.createNativeQuery(updateAccountBalanceSql)
                .setParameter("account_id", accountId)
                .setParameter("balance", newBalance)
                .executeUpdate();
    }
}
