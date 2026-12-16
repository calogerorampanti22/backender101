package calogerorampanti.backender101_esercizio9.dtos.response.customer;

import calogerorampanti.backender101_esercizio9.entities.Account;

import java.time.LocalDateTime;
import java.util.List;

public record GetCustomerInfoResponse(
        String firstName,
        String lastName,
        Integer age,
        String taxId,
        LocalDateTime createdAt,
        List<Account> relatedAccounts
) {
}
