package calogerorampanti.backender101_esercizio9.dtos.requests.account;

import java.math.BigDecimal;
import java.util.UUID;

public record DepositRequest(
        UUID accountId,
        BigDecimal amount
) {
}
