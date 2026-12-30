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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AccountServiceImpl unit tests")
class AccountServiceImplTest {

    @Mock
    private AccountsRepository accountsRepository;

    @Mock
    private CustomersRepository customersRepository;

    @Mock
    private AccountMapper accountMapper;

    @InjectMocks
    private AccountServiceImpl accountService;

    private UUID accountId;
    private UUID customerId;
    private LocalDateTime dateTime;
    private Account account;

    @BeforeEach
    void setUp() {
        accountId = UUID.randomUUID();
        customerId = UUID.randomUUID();
        dateTime = LocalDateTime.now();

        account = Account.builder()
                .accountId(accountId)
                .customerId(customerId)
                .iban("IT60X0542811101000000123456")
                .balance(BigDecimal.ZERO)
                .createdAt(dateTime)
                .build();
    }

    @Test
    @DisplayName("Restituisce il saldo dell'account")
    void shouldReturnAccountBalanceWhenAccountExists() {

        // Arrange
        GetAccountBalanceResponse expectedResponse = new GetAccountBalanceResponse(BigDecimal.ZERO);
        when(accountsRepository.findById(accountId)).thenReturn(Optional.of(account));
        when(accountMapper.toGetAccountBalanceResponse(account)).thenReturn(expectedResponse);

        // Act
        GetAccountBalanceResponse actualResponse = accountService.getAccountBalance(accountId, customerId);

        // Assert
        assertNotNull(actualResponse);
        assertEquals(expectedResponse, actualResponse);
        verify(accountsRepository).findById(accountId);
        verify(accountMapper).toGetAccountBalanceResponse(account);
    }

    @Test
    @DisplayName("Lancia una AccountNotFoundException quando l'account non esiste")
    void shouldThrowAccountNotFoundExceptionWhenAccountDoesNotExist() {

        // Arrange
        when(accountsRepository.findById(accountId)).thenReturn(Optional.empty());

        // Act e Assert
        AccountNotFoundException e = assertThrows(AccountNotFoundException.class,
                () -> accountService.getAccountBalance(accountId, customerId));

        assertEquals("Account with id " +  accountId + " not found", e.getMessage());
        verify(accountsRepository).findById(accountId);
        verifyNoInteractions(accountMapper);
    }

    @Test
    @DisplayName("Lancia una AccessToAccountBalanceDeniedException quando l'id del cliente non corrisponde a quello dell'account")
    void shouldThrowAccessToAccountBalanceDeniedExceptionWhenAccountDoesNotBelongToCustomer() {

        // Arrange
        UUID anotherCustomerId = UUID.randomUUID();
        when(accountsRepository.findById(accountId)).thenReturn(Optional.of(account));

        // Act e Assert
        AccessToAccountBalanceDeniedException e = assertThrows(
                AccessToAccountBalanceDeniedException.class,
                () -> accountService.getAccountBalance(accountId, anotherCustomerId)
        );

        assertEquals("Access denied", e.getMessage());
        verify(accountsRepository).findById(accountId);
        verifyNoInteractions(accountMapper);
    }

    @Test
    @DisplayName("Crea un nuovo account quando il cliente esiste nel database")
    void shouldCreateAccountWhenCustomerExists() {

        // Arrange
        Customer customer = Customer.builder()
                .customerId(customerId)
                .firstName("Mario")
                .lastName("Rossi")
                .age(30)
                .taxId("RSSMRA96A15H501Z")
                .createdAt(dateTime)
                .build();

        CreateNewAccountResponse expectedResponse = new CreateNewAccountResponse(
                "Mario",
                "Rossi",
                "IT60X0542811101000000123456",
                dateTime
        );

        when(accountsRepository.save(any(Account.class))).thenReturn(account);
        when(customersRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(accountMapper.toCreateNewAccountResponse(account, customer)).thenReturn(expectedResponse);

        // Act
        CreateNewAccountResponse actualResponse = accountService.createNewAccount(customerId);

        // Assert
        assertNotNull(actualResponse);
        assertEquals(expectedResponse, actualResponse);

        ArgumentCaptor<Account> accountCaptor = ArgumentCaptor.forClass(Account.class);
        verify(accountsRepository).save(accountCaptor.capture());

        Account savedAccount = accountCaptor.getValue();
        assertAll(
                () -> assertEquals(customerId, savedAccount.getCustomerId()),
                () -> assertEquals(BigDecimal.ZERO, savedAccount.getBalance()),
                () -> assertNotNull(savedAccount.getIban()),
                () -> assertTrue(savedAccount.getIban().startsWith("IT")),
                () -> assertNotNull(savedAccount.getCreatedAt())
        );

        verify(customersRepository).findById(customerId);
        verify(accountMapper).toCreateNewAccountResponse(account, customer);
    }

    @Test
    @DisplayName("Lancia una CustomerNotFoundException quando il cliente non esiste nel database")
    void shouldThrowCustomerNotFoundExceptionWhenCustomerDoesNotExist() {

        // Arrange
        when(customersRepository.findById(customerId)).thenReturn(Optional.empty());

        // Act e Assert
        CustomerNotFoundException e = assertThrows(
                CustomerNotFoundException.class,
                () -> accountService.createNewAccount(customerId));

        assertEquals("Customer with id " +  customerId + " not found", e.getMessage());

        verify(customersRepository).findById(customerId);
        verifyNoInteractions(accountsRepository, accountMapper);
    }
}
