package calogerorampanti.backender101_esercizio9.dtos.response.auth;

import java.time.LocalDateTime;

public record RegisterResponse(
    String username,
    String firstName,
    String lastName,
    Integer age,
    String taxId,
    LocalDateTime createdAt
) {}
