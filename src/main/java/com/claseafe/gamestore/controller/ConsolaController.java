package com.claseafe.gamestore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.claseafe.gamestore.model.Consola;
import com.claseafe.gamestore.service.ConsolaService;

@Controller
@RequestMapping("/consolas")
public class ConsolaController {

    @Autowired
    private ConsolaService consolaService;

    @GetMapping
    public String listar(Model model) {

        model.addAttribute(
                "consolas",
                consolaService.listarTodas());

        return "consola-lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {

        model.addAttribute(
                "consola",
                new Consola());

        return "consola-formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Consola consola) {

        consolaService.guardar(consola);

        return "redirect:/consolas";
    }
}