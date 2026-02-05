package com.yohan.banksimulatorapi.service;

import com.yohan.banksimulatorapi.exception.AccountNotFoundException;
import com.yohan.banksimulatorapi.exception.InsufficientBalanceException;
import com.yohan.banksimulatorapi.model.Account;
import com.yohan.banksimulatorapi.model.Transaction;
import com.yohan.banksimulatorapi.model.TransactionType;
import com.yohan.banksimulatorapi.repository.AccountRepository;
import com.yohan.banksimulatorapi.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountRepository accountRepository,
                              TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public Transaction credit(Long accountId, BigDecimal amount) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(AccountNotFoundException::new);

        account.setBalance(account.getBalance().add(amount));

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType(TransactionType.CREDIT);

        accountRepository.save(account);
        return transactionRepository.save(transaction);
    }

    public Transaction debit(Long accountId, BigDecimal amount) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(AccountNotFoundException::new);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException();
        }

        account.setBalance(account.getBalance().subtract(amount));

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType(TransactionType.DEBIT);

        accountRepository.save(account);
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getStatement(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }

    @Transactional
    public void transfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {

        if (fromAccountId.equals(toAccountId)) {
            throw new RuntimeException("Source and destination accounts must be different");
        }

        Account fromAccount = accountRepository.findById(fromAccountId)
                .orElseThrow(AccountNotFoundException::new);

        Account toAccount = accountRepository.findById(toAccountId)
                .orElseThrow(AccountNotFoundException::new);

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException();
        }

        // Débito
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));

        Transaction debit = new Transaction();
        debit.setAccount(fromAccount);
        debit.setAmount(amount);
        debit.setType(TransactionType.DEBIT);

        // Crédito
        toAccount.setBalance(toAccount.getBalance().add(amount));

        Transaction credit = new Transaction();
        credit.setAccount(toAccount);
        credit.setAmount(amount);
        credit.setType(TransactionType.CREDIT);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        transactionRepository.save(debit);
        transactionRepository.save(credit);
    }
}
