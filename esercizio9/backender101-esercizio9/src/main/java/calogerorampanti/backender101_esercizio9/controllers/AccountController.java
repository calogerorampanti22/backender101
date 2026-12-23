package calogerorampanti.backender101_esercizio9.controllers;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountResponse;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.DepositRequest;
import calogerorampanti.backender101_esercizio9.dtos.requests.account.WithdrawRequest;
import calogerorampanti.backender101_esercizio9.dtos.response.account.DepositResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.GetAccountBalanceResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.LastFiveTransactionResponse;
import calogerorampanti.backender101_esercizio9.dtos.response.account.WithdrawResponse;
import calogerorampanti.backender101_esercizio9.services.AccountService;
import calogerorampanti.backender101_esercizio9.services.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;
    private final TransactionService transactionService;

    public AccountController(AccountService accountService, TransactionService transactionService) {
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    @PostMapping("/create")
    public ResponseEntity<CreateNewAccountResponse> createNewAccount(@AuthenticationPrincipal Jwt jwt) {

        UUID customerId = UUID.fromString(jwt.getClaimAsString("customerId"));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(accountService.createNewAccount(customerId));
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<GetAccountBalanceResponse> getAccountBalance(@Valid @PathVariable UUID accountId, @AuthenticationPrincipal Jwt jwt) {

        UUID customerId = UUID.fromString(jwt.getClaimAsString("customerId"));

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountService.getAccountBalance(accountId, customerId));
    }

    @GetMapping("/{accountId}/lastFiveTransactions")
    public ResponseEntity<LastFiveTransactionResponse> getLastFiveTransactions(@Valid @PathVariable UUID accountId, @AuthenticationPrincipal Jwt jwt) {

        UUID customerId = UUID.fromString(jwt.getClaimAsString("customerId"));

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transactionService.getLastFiveTransactions(accountId, customerId));
    }

    @PostMapping("/deposit")
    public ResponseEntity<DepositResponse> deposit(@Valid @RequestBody DepositRequest request,  @AuthenticationPrincipal Jwt jwt) {

        UUID customerId = UUID.fromString(jwt.getClaimAsString("customerId"));

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transactionService.performDeposit(request, customerId));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<WithdrawResponse> withdraw(@Valid @RequestBody WithdrawRequest request, @AuthenticationPrincipal Jwt jwt) {

        UUID customerId = UUID.fromString(jwt.getClaimAsString("customerId"));

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transactionService.performWithdraw(request, customerId));
    }
}
