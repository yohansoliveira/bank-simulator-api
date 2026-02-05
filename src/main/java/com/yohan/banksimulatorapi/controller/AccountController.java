package com.yohan.banksimulatorapi.controller;

import com.yohan.banksimulatorapi.model.Account;
import com.yohan.banksimulatorapi.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping("/{clientId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Account create(@PathVariable Long clientId) {
        return service.create(clientId);
    }

    @GetMapping("/client/{clientId}")
    public List<Account> listByClient(@PathVariable Long clientId) {
        return service.findByClient(clientId);
    }
}
