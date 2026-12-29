package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.DepositRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.WithdrawRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.account.DepositResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.LastFiveTransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.WithdrawResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Transaction;
import calogerorampanti.backender101_esercizio9.entities.TransactionType;
import calogerorampanti.backender101_esercizio9.exceptions.*;
import calogerorampanti.backender101_esercizio9.mappers.TransactionMapper;
import calogerorampanti.backender101_esercizio9.repositories.AccountsNativeRepository;
import calogerorampanti.backender101_esercizio9.repositories.TransactionsNativeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final BigDecimal MAX_POSSIBLE_BALANCE = new BigDecimal("999999999999999.9999");

    private final TransactionsNativeRepository transactionsNativeRepository;

    private final AccountsNativeRepository accountsNativeRepository;

    private final TransactionMapper transactionMapper;

    public TransactionServiceImpl(TransactionsNativeRepository transactionsNativeRepository, AccountsNativeRepository accountsNativeRepository, TransactionMapper transactionMapper) {
        this.transactionsNativeRepository = transactionsNativeRepository;
        this.accountsNativeRepository = accountsNativeRepository;
        this.transactionMapper = transactionMapper;
    }

    @Override
    public LastFiveTransactionResponse getLastFiveTransactions(UUID accountId, UUID customerId) {

        // Verifico se esiste un account con l'account id passato
        Optional<Account> account = accountsNativeRepository.findById(accountId);
        // Se non esiste lancio un'eccezione NOT_FOUND
        if(account.isEmpty()) {
            throw new AccountNotFoundException("Account with id " + accountId + " not found");
        }

        // Se l'account non appartiene all'utente con il customerId passato lancio un'eccezione FORBIDDEN
        if(!account.get().getCustomerId().equals(customerId)) {
            throw new AccessToAccountBalanceDeniedException("Access denied");
        }

        // Recupero le ultime 5 transazioni di quell'account
        List<Transaction> lastFiveTransactions = transactionsNativeRepository.findTop5ByAccountIdOrderByPerformedAtDesc(accountId);

        if(lastFiveTransactions.isEmpty()) {
            throw new TransactionsNotFoundException("Transaction not founded for accountId " + accountId);
        }

        return transactionMapper.toLastFiveTransactionResponse(lastFiveTransactions, account.get());
    }

    @Override
    @Transactional
    public DepositResponse performDeposit(DepositRequest request, UUID customerId) {

        // Controllo se esiste nel database un account con l'accountId passato nella request
        Optional<Account> accountToDeposit = accountsNativeRepository.findById(request.accountId());
        if(accountToDeposit.isEmpty()) {
            throw new AccountNotFoundException("Account with id " + request.accountId() + " not found");
        }

        // Controllo se l'account appartiene all'utente che sta facendo la richiesta di deposito
        if(!accountToDeposit.get().getCustomerId().equals(customerId)) {
            throw new AccessToAccountBalanceDeniedException("Access denied");
        }

        // Mi assicuro che il valore del deposito sommato al balance dell'account non superi la soglia massima
        if(accountToDeposit.get().getBalance().add(request.amount()).compareTo(MAX_POSSIBLE_BALANCE) > 0) {
            throw new AccountBalanceTooHighException("Is not possible perform this deposit. Balance is too high");
        }

        // Creo la transazione
        var transactionToPerformBuilder = Transaction.builder()
                .accountId(request.accountId())
                .amount(request.amount())
                .balanceBeforeTransaction(accountToDeposit.get().getBalance());

        // Sommo la transazione al balance dell'account e aggiorno il record sul database
        BigDecimal newBalance = accountToDeposit.get().getBalance().add(request.amount());
        accountsNativeRepository.updateBalance(accountToDeposit.get().getAccountId(), newBalance);

        // Imposto i campi rimanenti
        Transaction transactionToPerform = transactionToPerformBuilder
                .balanceAfterTransaction(accountToDeposit.get().getBalance())
                .transactionType(TransactionType.DEPOSIT)
                .performedAt(LocalDateTime.now())
                .build();

        // Salvo la transazione sul database
        transactionsNativeRepository.save(transactionToPerform);

        // Restituisco il DTO response
        return transactionMapper.toDepositResponse(transactionToPerform, accountToDeposit.get());

    }

    @Override
    @Transactional
    public WithdrawResponse performWithdraw(WithdrawRequest request, UUID customerId) {

        // Controllo se esiste nel database un account con l'accountId passato nella request
        Optional<Account> accountToWithdraw = accountsNativeRepository.findById(request.accountId());
        if(accountToWithdraw.isEmpty()) {
            throw new AccountNotFoundException("Account with id " + request.accountId() + " not found");
        }

        // Controllo se l'account appartiene all'utente che sta facendo la richiesta di deposito
        if(!accountToWithdraw.get().getCustomerId().equals(customerId)) {
            throw new AccessToAccountBalanceDeniedException("Access denied");
        }

        // Mi assicuro che il valore del prelievo sottratto al balance dell'account non sia minore di 0
        if(accountToWithdraw.get().getBalance().subtract(request.amount()).compareTo(BigDecimal.ZERO) < 0) {
            throw new AccountBalanceTooLowException("Is not possible perform this deposit. Insufficient funds");
        }

        // Creo la transazione
        var transactionToPerformBuilder = Transaction.builder()
                .accountId(request.accountId())
                .amount(request.amount())
                .balanceBeforeTransaction(accountToWithdraw.get().getBalance());

        // Sottraggo l'importo della transazione al balance dell'account e aggiorno il record sul database
        BigDecimal newBalance = accountToWithdraw.get().getBalance().subtract(request.amount());
        accountsNativeRepository.updateBalance(accountToWithdraw.get().getAccountId(), newBalance);

        // Imposto i campi rimanenti
        Transaction transactionToPerform = transactionToPerformBuilder
                .balanceAfterTransaction(accountToWithdraw.get().getBalance())
                .transactionType(TransactionType.WITHDRAW)
                .performedAt(LocalDateTime.now())
                .build();

        // Salvo la transazione sul database
        transactionsNativeRepository.save(transactionToPerform);

        // Restituisco il DTO response
        return transactionMapper.toWithdrawResponse(transactionToPerform, accountToWithdraw.get());
    }
}
