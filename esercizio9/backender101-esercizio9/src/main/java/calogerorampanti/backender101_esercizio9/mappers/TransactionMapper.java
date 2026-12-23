package calogerorampanti.backender101_esercizio9.mappers;

import calogerorampanti.backender101_esercizio9.dtos.response.account.DepositResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.LastFiveTransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.TransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.WithdrawResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    // TransactionResponse
    TransactionResponse toTransactionResponse(Transaction transaction, Account account);

    // LastFiveTransactionResponse
    @Mapping(source = "account.iban", target = "accountIban")
    LastFiveTransactionResponse toLastFiveTransactionResponse(List<Transaction> lastFiveTransactions, Account account);

    // DepositResponse
    @Mapping(source = "account.accountId", target = "accountId")
    DepositResponse toDepositResponse(Transaction transaction, Account account);

    // WithdrawResponse
    @Mapping(source = "account.accountId", target = "accountId")
    WithdrawResponse toWithdrawResponse(Transaction transaction, Account account);
}
