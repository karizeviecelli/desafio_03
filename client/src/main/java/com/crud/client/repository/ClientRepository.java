package com.crud.client.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.client.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long>{
    
}
