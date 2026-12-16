package calogerorampanti.backender101_esercizio9.dtos.response.account;

import java.math.BigDecimal;

public record GetAccountBalanceResponse(
        String iban,
        BigDecimal balance
) {
}
