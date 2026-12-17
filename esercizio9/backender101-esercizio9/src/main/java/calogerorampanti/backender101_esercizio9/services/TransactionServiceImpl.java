package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.DepositRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.WithdrawRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.account.DepositResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.LastFiveTransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.TransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.WithdrawResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Transaction;
import calogerorampanti.backender101_esercizio9.entities.TransactionType;
import calogerorampanti.backender101_esercizio9.exceptions.AccountBalanceTooHighException;
import calogerorampanti.backender101_esercizio9.exceptions.AccountNotFoundException;
import calogerorampanti.backender101_esercizio9.mappers.TransactionMapper;
import calogerorampanti.backender101_esercizio9.repositories.AccountsRepository;
import calogerorampanti.backender101_esercizio9.repositories.TransactionsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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

        // Controllo se esiste nel database un account con l'accountId passato nella request
        Optional<Account> accountToDeposit = accountsRepository.findById(request.accountId());
        if(accountToDeposit.isEmpty()) {
            throw new AccountNotFoundException("Account with id " + request.accountId() + " not found");
        }

        // Mi assicuro che il valore del deposito sommato al balance dell'account non superi la soglia massima
        if(accountToDeposit.get().getBalance().add(request.amount()).compareTo(new BigDecimal("999999999999999.9999")) > 0) {
            throw new AccountBalanceTooHighException("Is not possible perform this deposit");
        }

        // Creo la transazione
        Transaction transactionToPerform = new Transaction();
        transactionToPerform.setAccountId(request.accountId());
        transactionToPerform.setAmount(request.amount());
        transactionToPerform.setBalanceBeforeTransaction(accountToDeposit.get().getBalance());

        // Sommo la transazione al balance dell'account e aggiorno il record sul database
        accountToDeposit.get().setBalance(accountToDeposit.get().getBalance().add(request.amount()));
        accountsRepository.save(accountToDeposit.get());

        // Imposto i campi rimanenti
        transactionToPerform.setBalanceAfterTransaction(accountToDeposit.get().getBalance());
        transactionToPerform.setTransactionType(TransactionType.DEPOSIT);
        transactionToPerform.setPerformedAt(LocalDateTime.now());

        // Salvo la transazione sul database
        transactionsRepository.save(transactionToPerform);

        // Restituisco il DTO response
        return transactionMapper.toDepositResponse(transactionToPerform, accountToDeposit.get());

    }

    @Override
    public WithdrawResponse performWithdraw(WithdrawRequest request) {
        return null;
    }
}
