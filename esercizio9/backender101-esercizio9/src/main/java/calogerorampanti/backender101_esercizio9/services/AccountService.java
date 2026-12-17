package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.GetAccountBalanceResponse;

import java.util.UUID;

public interface AccountService {

    GetAccountBalanceResponse getAccountBalance(UUID accountId);

    CreateNewAccountResponse createNewAccount(CreateNewAccountRequest request);
}
