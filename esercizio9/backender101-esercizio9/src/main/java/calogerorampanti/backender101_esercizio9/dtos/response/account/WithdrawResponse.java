package calogerorampanti.backender101_esercizio9.dtos.response.account;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record WithdrawResponse(
        UUID accountId,
        BigDecimal amount,
        LocalDateTime performedAt
) {
}
