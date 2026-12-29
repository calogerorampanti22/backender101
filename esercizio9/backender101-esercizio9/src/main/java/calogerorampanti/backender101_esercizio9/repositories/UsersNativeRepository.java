package calogerorampanti.backender101_esercizio9.repositories;

import calogerorampanti.backender101_esercizio9.entities.User;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Repository
public class UsersNativeRepository {
    
    private final EntityManager entityManager;
    private final String createUserSql;
    private final String existsByUsernameSql;
    
    public UsersNativeRepository(
            EntityManager entityManager,
            @Value("classpath:sql/users/create_user.sql") Resource createUserSqlFile,
            @Value("classpath:sql/users/exists_by_username.sql") Resource existsByUsernameSqlFile
    ) throws IOException {
        this.entityManager = entityManager;
        this.createUserSql = createUserSqlFile.getContentAsString(StandardCharsets.UTF_8);
        this.existsByUsernameSql = existsByUsernameSqlFile.getContentAsString(StandardCharsets.UTF_8);
    }

    @Transactional
    public void save(User newUser) {
        if(newUser.getUserId() == null) newUser.setUserId(UUID.randomUUID());

        entityManager.createNativeQuery(createUserSql)
                .setParameter("user_id", newUser.getUserId())
                .setParameter("customer_id", newUser.getCustomerId())
                .setParameter("username", newUser.getUsername())
                .setParameter("password", newUser.getPassword())
                .setParameter("role", newUser.getRole().name())
                .executeUpdate();
    }

    public boolean existsByUsername(String username) {
        return Boolean.TRUE.equals(
                entityManager.createNativeQuery(existsByUsernameSql, Boolean.class)
                .setParameter("username", username)
                .getSingleResult()
        );
    }
}
