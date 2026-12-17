package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.GetAccountBalanceResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Customer;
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

    @Autowired
    private AccountsRepository accountsRepository;

    @Autowired
    private CustomersRepository customersRepository;

    @Autowired
    private AccountMapper accountMapper;

    @Override
    public GetAccountBalanceResponse getAccountBalance(UUID accountId) {
        // Verifico se esiste un Account con l'accountId passato nella request
        Optional<Account> account = accountsRepository.findById(accountId);

        // Se non esiste lancio un'eccezione NOT_FOUND
        if(account.isEmpty()) {
            throw new AccountNotFoundException("Account with id " +  accountId + " not found");
        }

        return accountMapper.toGetAccountBalanceResponse(account.get());
    }

    @Override
    public CreateNewAccountResponse createNewAccount(CreateNewAccountRequest request) {

        // Converto in entity
        Account accountToCreate = accountMapper.toEntity(request);

        // Controllo se non esiste un cliente con il customerId passato nella request
        Optional<Customer> customer = customersRepository.findById(accountToCreate.getCustomerId());
        if(customer.isEmpty()) {
            throw new CustomerNotFoundException("Customer with id " + accountToCreate.getCustomerId() + " not found");
        }

        // Creo un codice IBAN da assegnare al nuovo conto e lo assegno al nuovo account
        String newIban = Iban.random(CountryCode.IT).toString();
        accountToCreate.setIban(newIban);

        // Imposto il balance a 0
        accountToCreate.setBalance(BigDecimal.ZERO);

        // Aggiungo il timestamp
        accountToCreate.setCreatedAt(LocalDateTime.now());

        // Salvo sul database e converto in CreateNewAccountResponse
        return accountMapper.toCreateNewAccountResponse(accountsRepository.save(accountToCreate), customer.get());

    }
}
