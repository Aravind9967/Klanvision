package com.klanvisionbank.klanvision_bank.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klanvisionbank.klanvision_bank.Entity.Account;
import com.klanvisionbank.klanvision_bank.Entity.Transaction;
import com.klanvisionbank.klanvision_bank.Services.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<Account> openAccount(@RequestBody Account req) {
        Account account = accountService.openAccount(
                req.getCustomerName(),
                req.getEmail(),
                req.getPhone(),
                req.getPin(),
                req.getBalance()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }

    @GetMapping
    public List<Account> allAccounts() {
        return accountService.allAccounts();
    }

    @GetMapping("/{accountNumber}")
    public Account getAccount(@PathVariable String accountNumber) {
        return accountService.getAccount(accountNumber);
    }

    @GetMapping("/search")
    public List<Account> search(@RequestParam String name) {
        return accountService.searchByName(name);
    }

    @PostMapping("/{accountNumber}/verify-pin")
    public ResponseEntity<Boolean> verifyPin(@PathVariable String accountNumber,
                                              @RequestParam String pin) {
        return ResponseEntity.ok(accountService.verifyPin(accountNumber, pin));
    }

    @PostMapping("/{accountNumber}/deposit")
    public Account deposit(@PathVariable String accountNumber, @RequestParam BigDecimal amount) {
        return accountService.deposit(accountNumber, amount);
    }

    @PostMapping("/{accountNumber}/withdraw")
    public Account withdraw(@PathVariable String accountNumber, @RequestParam BigDecimal amount) {
        return accountService.withdraw(accountNumber, amount);
    }

    @PostMapping("/transfer")
    public ResponseEntity<Void> transfer(@RequestParam String fromAccountNumber,
                                          @RequestParam String toAccountNumber,
                                          @RequestParam BigDecimal amount,
                                          @RequestParam String pin) {
        accountService.transfer(fromAccountNumber, toAccountNumber, amount, pin);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{accountNumber}/transactions")
    public List<Transaction> transactions(@PathVariable String accountNumber) {
        return accountService.getTransactionsHistory(accountNumber);
    }
}