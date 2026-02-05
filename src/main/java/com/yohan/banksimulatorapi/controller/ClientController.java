package com.yohan.banksimulatorapi.controller;

import com.yohan.banksimulatorapi.dto.ClientRequestDTO;
import com.yohan.banksimulatorapi.model.Client;
import com.yohan.banksimulatorapi.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Client create(@RequestBody ClientRequestDTO dto) {
        return service.create(dto);
    }
}
