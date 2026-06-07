package com.claseafe.gamestore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.claseafe.gamestore.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}