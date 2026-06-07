package com.claseafe.gamestore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.claseafe.gamestore.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}