package com.claseafe.gamestore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.claseafe.gamestore.model.Consola;
import com.claseafe.gamestore.repository.ConsolaRepository;

@Service
public class ConsolaService {

    @Autowired
    private ConsolaRepository consolaRepository;

    public List<Consola> listarTodas() {
        return consolaRepository.findAll();
    }

    public Consola guardar(Consola consola) {
        return consolaRepository.save(consola);
    }
}