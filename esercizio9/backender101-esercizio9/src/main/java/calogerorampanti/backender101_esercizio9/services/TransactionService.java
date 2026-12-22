package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.DepositRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.WithdrawRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.account.DepositResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.LastFiveTransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.WithdrawResponse;

import java.util.UUID;

public interface TransactionService {

    LastFiveTransactionResponse getLastFiveTransactions(UUID accountId, UUID customerId);

    DepositResponse performDeposit(DepositRequest request, UUID customerId);

    WithdrawResponse performWithdraw(WithdrawRequest request, UUID customerId);

}
