package calogerorampanti.backender101_esercizio9.dtos.response.customer;

import java.time.LocalDateTime;

public record CreateNewCustomerResponse(
        String firstName,
        String lastName,
        Integer age,
        String taxId,
        LocalDateTime createdAt
) {
}
