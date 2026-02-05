package com.yohan.banksimulatorapi.service;

import com.yohan.banksimulatorapi.exception.ClientNotFoundException;
import com.yohan.banksimulatorapi.model.Account;
import com.yohan.banksimulatorapi.model.Client;
import com.yohan.banksimulatorapi.repository.AccountRepository;
import com.yohan.banksimulatorapi.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    public AccountService(AccountRepository accountRepository,
                          ClientRepository clientRepository) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public Account create(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(ClientNotFoundException::new);

        Account account = new Account();
        account.setClient(client);
        account.setNumber(UUID.randomUUID().toString());

        return accountRepository.save(account);
    }

    public List<Account> findByClient(Long clientId) {
        return accountRepository.findByClientId(clientId);
    }
}
