package calogerorampanti.backender101_esercizio9.dtos.requests.account;

import java.time.LocalDateTime;

public record CreateNewAccountResponse(
        String customerFirstName,
        String customerLastName,
        String iban,
        LocalDateTime createdAt
) {
}
