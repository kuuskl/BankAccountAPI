package com.bank.account.controller;

import com.bank.account.service.AccountControllerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final AccountControllerService accountControllerService;

    public AccountController(AccountControllerService accountControllerService) {
        this.accountControllerService = accountControllerService;
    }

    @GetMapping("/{iban}")
    public AccountV1 get(@PathVariable String iban) {
        return accountControllerService.getAccount(iban);
    }

    @PutMapping("add/{iban}")
    public BalanceV1 addToBalance(@PathVariable String iban, @RequestBody BalanceV1 balance) {
        return accountControllerService.addToBalance(iban, balance);
    }

    @PutMapping("debit/{iban}")
    public BalanceV1 debitFromBalance(@PathVariable String iban, @RequestBody BalanceV1 balance) {
        return accountControllerService.debitFromBalance(iban, balance);
    }

    @PutMapping("exchange/{iban}/{from}/{to}/{amount}")
    public List<BalanceV1> exchangeCurrency(@PathVariable String iban, @PathVariable String from, @PathVariable String to, @PathVariable String amount) {
        return accountControllerService.currencyExchange(iban, from, to, amount);
    }

    @GetMapping("/currencies")
    public List<CurrencyV1> getCurrencies() {
        return accountControllerService.getCurrencies();
    }

}