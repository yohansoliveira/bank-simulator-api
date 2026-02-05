package com.yohan.banksimulatorapi.service;

import com.yohan.banksimulatorapi.dto.ClientRequestDTO;
import com.yohan.banksimulatorapi.exception.ClientAlreadyExistsException;
import com.yohan.banksimulatorapi.model.Client;
import com.yohan.banksimulatorapi.repository.ClientRepository;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

    private final ClientRepository repository;

    public ClientService(ClientRepository repository) {
        this.repository = repository;
    }

    public Client create(ClientRequestDTO dto) {
        if (repository.existsByDocument(dto.getDocument())) {
            throw new ClientAlreadyExistsException();
        }

        Client client = new Client();
        client.setName(dto.getName());
        client.setDocument(dto.getDocument());

        return repository.save(client);
    }
}
