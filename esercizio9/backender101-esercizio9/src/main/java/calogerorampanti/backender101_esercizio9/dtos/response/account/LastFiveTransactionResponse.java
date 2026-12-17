package calogerorampanti.backender101_esercizio9.dtos.response.account;

import java.util.List;

public record LastFiveTransactionResponse(
        String accountIban,
        List<TransactionResponse> lastFiveTransactions
) {
}
