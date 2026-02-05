package com.yohan.banksimulatorapi.controller;

import com.yohan.banksimulatorapi.model.Transaction;
import com.yohan.banksimulatorapi.service.TransactionService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.yohan.banksimulatorapi.dto.TransferRequestDTO;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/credit/{accountId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction credit(@PathVariable Long accountId,
                              @RequestParam BigDecimal amount) {
        return service.credit(accountId, amount);
    }

    @PostMapping("/debit/{accountId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction debit(@PathVariable Long accountId,
                             @RequestParam BigDecimal amount) {
        return service.debit(accountId, amount);
    }

    @GetMapping("/account/{accountId}")
    public List<Transaction> statement(@PathVariable Long accountId) {
        return service.getStatement(accountId);
    }

    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void transfer(@RequestBody TransferRequestDTO dto) {
        service.transfer(
                dto.getFromAccountId(),
                dto.getToAccountId(),
                dto.getAmount()
        );
    }
}
