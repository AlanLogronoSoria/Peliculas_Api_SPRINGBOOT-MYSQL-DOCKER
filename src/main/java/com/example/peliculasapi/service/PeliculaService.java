package com.example.peliculasapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.peliculasapi.model.Pelicula;
import com.example.peliculasapi.repository.PeliculaRepository;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository repository;

    public List<Pelicula> obtenerPeliculas() {
        return repository.findAll();
    }
}