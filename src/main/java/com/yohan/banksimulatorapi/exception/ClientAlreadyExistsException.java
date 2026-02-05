package com.yohan.banksimulatorapi.exception;

public class ClientAlreadyExistsException extends RuntimeException {
    public ClientAlreadyExistsException() {
        super("Client already exists");
    }
}
