package com.example.peliculasapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.peliculasapi.model.Pelicula;
import com.example.peliculasapi.service.PeliculaService;

@RestController
public class PeliculaController {

    @Autowired
    private PeliculaService service;

    @GetMapping("/peliculas")
    public List<Pelicula> obtenerPeliculas() {
        return service.obtenerPeliculas();
    }
}