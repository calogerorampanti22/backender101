package calogerorampanti.backender101_esercizio9.repositories;

import calogerorampanti.backender101_esercizio9.entities.Customer;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CustomersNativeRepository {

    private final EntityManager entityManager;
    private final String findByCustomerIdSql;
    private final String existsByTaxIdSql;
    private final String createCustomerSql;

    public CustomersNativeRepository(
            EntityManager entityManager,
            @Value("classpath:sql/customers/find_by_customer_id.sql") Resource findByCustomerIdSqlFile,
            @Value("classpath:sql/customers/exists_by_tax_id.sql") Resource existsByTaxIdSqlFile,
            @Value("classpath:sql/customers/create_customer.sql") Resource createCustomerSqlFile
    ) throws IOException {
        this.entityManager = entityManager;
        this.findByCustomerIdSql = findByCustomerIdSqlFile.getContentAsString(StandardCharsets.UTF_8);
        this.existsByTaxIdSql = existsByTaxIdSqlFile.getContentAsString(StandardCharsets.UTF_8);
        this.createCustomerSql = createCustomerSqlFile.getContentAsString(StandardCharsets.UTF_8);
    }

    public Optional<Customer> findById(UUID customerId) {
        Customer customer = (Customer) entityManager
                .createNativeQuery(findByCustomerIdSql, Customer.class)
                .setParameter("customer_id", customerId)
                .getSingleResultOrNull();

        return Optional.ofNullable(customer);
    }

    public boolean existsByTaxId(String taxId) {
        return Boolean.TRUE.equals(entityManager.createNativeQuery(existsByTaxIdSql, Boolean.class)
                .setParameter("tax_id", taxId)
                .getSingleResult());
    }

    @Transactional
    public Customer save(Customer customer) {
        if(customer.getCustomerId() == null) customer.setCustomerId(UUID.randomUUID());

        entityManager.createNativeQuery(createCustomerSql)
                .setParameter("customer_id", customer.getCustomerId())
                .setParameter("first_name", customer.getFirstName())
                .setParameter("last_name", customer.getLastName())
                .setParameter("age", customer.getAge())
                .setParameter("tax_id", customer.getTaxId())
                .setParameter("created_at", customer.getCreatedAt())
                .executeUpdate();

        return customer;
    }
}
