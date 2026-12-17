package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.DepositRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.WithdrawRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.account.DepositResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.LastFiveTransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.TransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.WithdrawResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Transaction;
import calogerorampanti.backender101_esercizio9.exceptions.AccountNotFoundException;
import calogerorampanti.backender101_esercizio9.mappers.TransactionMapper;
import calogerorampanti.backender101_esercizio9.repositories.AccountsRepository;
import calogerorampanti.backender101_esercizio9.repositories.TransactionsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionsRepository transactionsRepository;

    @Autowired
    private AccountsRepository accountsRepository;

    @Autowired
    private TransactionMapper transactionMapper;

    @Override
    public LastFiveTransactionResponse getLastFiveTransactions(UUID accountId) {

        // Verifico se esiste un account con l'account id passato
        Optional<Account> account = accountsRepository.findById(accountId);
        // Se non esiste lancio un'eccezione NOT_FOUND
        if(account.isEmpty()) {
            throw new AccountNotFoundException("Account with id " + accountId + " not found");
        }

        // Recupero le ultime 5 transazioni di quell'account
        List<Transaction> lastFiveTransactions = transactionsRepository.findTop5ByAccountIdOrderByPerformedAtDesc(accountId);

        return transactionMapper.toLastFiveTransactionResponse(lastFiveTransactions, account.get());
    }

    @Override
    public DepositResponse performDeposit(DepositRequest request) {
        return null;
    }

    @Override
    public WithdrawResponse performWithdraw(WithdrawRequest request) {
        return null;
    }
}
