package calogerorampanti.backender101_esercizio9.dtos.response.account;

import calogerorampanti.backender101_esercizio9.entities.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        BigDecimal amount,
        TransactionType transactionType,
        BigDecimal balanceBeforeTransaction,
        BigDecimal balanceAfterTransaction,
        LocalDateTime performedAt

) {
}
