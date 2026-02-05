package com.yohan.banksimulatorapi.repository;

import com.yohan.banksimulatorapi.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    boolean existsByDocument(String document);
}
