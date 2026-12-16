package calogerorampanti.backender101_esercizio9.dtos.response.customer;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountDetailsResponse(
        String iban,
        BigDecimal balance,
        LocalDateTime createdAt
) {
}
