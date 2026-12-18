package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.response.customer.AccountDetailsResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import calogerorampanti.backender101_esercizio9.exceptions.CustomerNotFoundException;
import calogerorampanti.backender101_esercizio9.mappers.CustomerMapper;
import calogerorampanti.backender101_esercizio9.repositories.AccountsRepository;
import calogerorampanti.backender101_esercizio9.repositories.CustomersRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceImplTest {

    @Mock // Crea una versione fake di CustomersRepository
    private CustomersRepository customersRepository;

    @Mock // Crea una versione fake di AccountsRepository
    private AccountsRepository accountsRepository;

    @Mock // Crea una versione fake di CustomerMapper
    private CustomerMapper customerMapper;

    @InjectMocks // Crea il service reale e gli inietta le dipendenze mockate
    private CustomerServiceImpl customerServiceImpl;

    @Test
    void getCustomer_whenNotExists_throwsCustomerNotFoundException() { // Convenzione metodo_scenario_risultatoAtteso

        // Given (preparazione dello scenario)
        UUID customerId = UUID.randomUUID(); // Creazione di un id fittizio da passare al metodo
        when(customersRepository.findById(customerId)).thenReturn(Optional.empty()); // Stubbing (istruzione del mock)

        // When e Then (esecuzione e verifiche)
        assertThrows(CustomerNotFoundException.class, () -> customerServiceImpl.getCustomer(customerId)); // Controllo che venga effettivamente lanciata un'eccezione

        // Verifica del comportamento
        verifyNoInteractions(accountsRepository, customerMapper); // Verifico che il service si sia interrotto subito senza chiamare accountsRepository e customerMapper
    }

    @Test
    void getCustomer_whenExists_returnCustomerInfo() {

        // Given
        UUID customerId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();

        Customer customer = Customer.builder()
                .customerId(customerId)
                .firstName("Mario")
                .lastName("Rossi")
                .age(30)
                .taxId("RSSMRA96A01H501Z")
                .createdAt(now)
                .build();

        Account account = Account.builder()
                .accountId(UUID.randomUUID())
                .customerId(customerId)
                .iban("IT60X0542811101000000123456")
                .balance(new BigDecimal("100.00"))
                .createdAt(now)
                .build();

        List<Account> customerAccounts = List.of(account);

        GetCustomerInfoResponse expectedResponse = new GetCustomerInfoResponse(
                "Mario",
                "Rossi",
                30,
                "RSSMRA96A01H501Z",
                now,
                List.of(new AccountDetailsResponse(
                        account.getIban(),
                        account.getBalance(),
                        now
                ))
        );

        when(customersRepository.findById(customerId)).thenReturn(Optional.of(customer));

        when(accountsRepository.findAllByCustomerId(customerId)).thenReturn(customerAccounts);

        when(customerMapper.customerToGetCustomerInfoResponse(customer, customerAccounts)).thenReturn(expectedResponse);

        // When
        GetCustomerInfoResponse result = customerServiceImpl.getCustomer(customerId);

        // Then
        assertNotNull(result);
        assertEquals(expectedResponse, result);

        verify(customersRepository).findById(customerId);
        verify(accountsRepository).findAllByCustomerId(customerId);
        verify(customerMapper).customerToGetCustomerInfoResponse(customer, customerAccounts);
    }

}
