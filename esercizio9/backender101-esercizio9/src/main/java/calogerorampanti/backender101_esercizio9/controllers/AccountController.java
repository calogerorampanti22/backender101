package calogerorampanti.backender101_esercizio9.controllers;

import calogerorampanti.backender101_esercizio9.dtos.requests.account.CreateNewAccountRequest;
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
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/create")
    public ResponseEntity<CreateNewAccountResponse> createNewAccount(@Valid @RequestBody CreateNewAccountRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(accountService.createNewAccount(request));
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<GetAccountBalanceResponse> getAccountBalance(@Valid @PathVariable UUID accountId) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(accountService.getAccountBalance(accountId));
    }

    @GetMapping("/{accountId}/lastFiveTransactions")
    public ResponseEntity<LastFiveTransactionResponse> getLastFiveTransactions(@Valid @PathVariable UUID accountId) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transactionService.getLastFiveTransactions(accountId));
    }

    @PostMapping("/deposit")
    public ResponseEntity<DepositResponse> deposit(@Valid @RequestBody DepositRequest request) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transactionService.performDeposit(request));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<WithdrawResponse> withdraw(@Valid @RequestBody WithdrawRequest request) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(transactionService.performWithdraw(request));
    }
}
