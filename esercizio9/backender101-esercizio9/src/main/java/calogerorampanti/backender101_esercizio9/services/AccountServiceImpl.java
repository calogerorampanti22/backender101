package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.GetAccountBalanceResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import calogerorampanti.backender101_esercizio9.exceptions.AccessToAccountBalanceDeniedException;
import calogerorampanti.backender101_esercizio9.exceptions.AccountNotFoundException;
import calogerorampanti.backender101_esercizio9.exceptions.CustomerNotFoundException;
import calogerorampanti.backender101_esercizio9.mappers.AccountMapper;
import calogerorampanti.backender101_esercizio9.repositories.AccountsRepository;
import calogerorampanti.backender101_esercizio9.repositories.CustomersRepository;
import org.iban4j.CountryCode;
import org.iban4j.Iban;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountsRepository accountsRepository;
    private final CustomersRepository customersRepository;
    private final AccountMapper accountMapper;

    private AccountServiceImpl(AccountsRepository accountsRepository, CustomersRepository customersRepository, AccountMapper accountMapper) {
        this.accountsRepository = accountsRepository;
        this.customersRepository = customersRepository;
        this.accountMapper = accountMapper;
    }

    @Override
    public GetAccountBalanceResponse getAccountBalance(UUID accountId, UUID customerId) {
        // Verifico se esiste un Account con l'accountId passato nella request
        Optional<Account> account = accountsRepository.findById(accountId);

        // Se non esiste lancio un'eccezione NOT_FOUND
        if(account.isEmpty()) {
            throw new AccountNotFoundException("Account with id " +  accountId + " not found");
        }

        // Se l'account non appartiene all'utente con il customerId passato lancio un'eccezione FORBIDDEN
        if(!account.get().getCustomerId().equals(customerId)) {
            throw new AccessToAccountBalanceDeniedException("Access denied");
        }

        return accountMapper.toGetAccountBalanceResponse(account.get());
    }

    @Override
    public CreateNewAccountResponse createNewAccount(UUID customerId) {

        // Controllo se non esiste un cliente con il customerId passato nella request
        Optional<Customer> customer = customersRepository.findById(customerId);
        if(customer.isEmpty()) {
            throw new CustomerNotFoundException("Customer with id " + customerId + " not found");
        }

        Account accountToCreate = Account.builder()
                .customerId(customerId)
                .iban(Iban.random(CountryCode.IT).toString())
                .balance(BigDecimal.ZERO)
                .createdAt(LocalDateTime.now())
                .build();

        // Salvo sul database e converto in CreateNewAccountResponse
        return accountMapper.toCreateNewAccountResponse(accountsRepository.save(accountToCreate), customer.get());

    }
}
