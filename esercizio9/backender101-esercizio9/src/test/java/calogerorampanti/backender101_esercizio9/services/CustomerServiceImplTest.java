package calogerorampanti.backender101_esercizio9.services;

import calogerorampanti.backender101_esercizio9.dtos.response.customer.AccountDetailsResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.customer.GetCustomerInfoResponse;
import calogerorampanti.backender101_esercizio9.entities.Account;
import calogerorampanti.backender101_esercizio9.entities.Customer;
import calogerorampanti.backender101_esercizio9.exceptions.CustomerNotFoundException;
import calogerorampanti.backender101_esercizio9.mappers.CustomerMapper;
import calogerorampanti.backender101_esercizio9.repositories.AccountsRepository;
import calogerorampanti.backender101_esercizio9.repositories.CustomersRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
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
@DisplayName("CustomerServiceImpl unit tests")
public class CustomerServiceImplTest {

    @Mock
    private CustomersRepository customersRepository;

    @Mock
    private AccountsRepository accountsRepository;

    @Mock
    private CustomerMapper customerMapper;

    @InjectMocks
    private CustomerServiceImpl customerService;

    private UUID customerId;
    private LocalDateTime dateTime;
    private Customer customer;

    @BeforeEach
    void setUp() {
        customerId = UUID.randomUUID();
        dateTime = LocalDateTime.now();
        customer = Customer.builder()
                .customerId(customerId)
                .firstName("Mario")
                .lastName("Rossi")
                .age(30)
                .taxId("RSSMRA96A15H501Z")
                .createdAt(dateTime)
                .build();
    }

    @Test
    @DisplayName("Restituisce i dati del cliente con i relativi conti quando il cliente esiste")
    void shouldReturnCustomerInfoWhenCustomerExists() {

        // Arrange
        Account account = Account.builder()
                .accountId(UUID.randomUUID())
                .customerId(customerId)
                .iban("IT60X0542811101000000123456")
                .balance(new BigDecimal("1500.00"))
                .createdAt(dateTime)
                .build();
        List<Account> relatedAccounts = List.of(account);

        GetCustomerInfoResponse expectedResponse = new GetCustomerInfoResponse(
                "Mario",
                "Rossi",
                30,
                "RSSMRA96A15H501Z",
                dateTime,
                List.of(new AccountDetailsResponse(
                        account.getIban(),
                        account.getBalance(),
                        account.getCreatedAt()
                ))
        );

        when(customersRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(accountsRepository.findAllByCustomerId(customerId)).thenReturn(relatedAccounts);
        when(customerMapper.customerToGetCustomerInfoResponse(customer, relatedAccounts)).thenReturn(expectedResponse);

        // Act
        GetCustomerInfoResponse actualResponse = customerService.getCustomer(customerId);

        // Assert
        assertNotNull(actualResponse);
        assertEquals(expectedResponse, actualResponse);
        verify(customersRepository).findById(customerId);
        verify(accountsRepository).findAllByCustomerId(customerId);
        verify(customerMapper).customerToGetCustomerInfoResponse(customer, relatedAccounts);
    }

    @Test
    @DisplayName("Restituisce la lista dei conti vuota se il cliente esiste ma non ha conti")
    void shouldReturnCustomerInfoWithEmptyAccountsWhenCustomerHasNoAccounts() {

        // Arrange
        List<Account> emptyAccounts = List.of();
        GetCustomerInfoResponse expectedResponse = new GetCustomerInfoResponse(
                "Mario",
                "Rossi",
                30,
                "RSSMRA96A15H501Z",
                dateTime,
                List.of()
        );

        when(customersRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(accountsRepository.findAllByCustomerId(customerId)).thenReturn(emptyAccounts);
        when(customerMapper.customerToGetCustomerInfoResponse(customer, emptyAccounts)).thenReturn(expectedResponse);

        // Act
        GetCustomerInfoResponse actualResponse = customerService.getCustomer(customerId);

        // Assert
        assertAll(
                () -> assertEquals(expectedResponse, actualResponse),
                () -> assertTrue(actualResponse.relatedAccounts().isEmpty())
        );

        verify(accountsRepository).findAllByCustomerId(customerId);
    }

    @Test
    @DisplayName("Lancia un'eccezione se il cliente non esiste sul database")
    void shouldThrowCustomerNotFoundExceptionWhenCustomerDoesNotExist() {

        // Arrange
        when(customersRepository.findById(customerId)).thenReturn(Optional.empty());

        // Act e Assert
        CustomerNotFoundException e = assertThrows(
                CustomerNotFoundException.class,
                () -> customerService.getCustomer(customerId));

        assertEquals("Customer with id " + customerId + " not found", e.getMessage());
        verify(customersRepository).findById(customerId);
        verifyNoInteractions(accountsRepository, customerMapper);
    }
}
