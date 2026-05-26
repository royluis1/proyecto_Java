package com.alquileres.api.controller;

import com.alquileres.api.model.Departamento;
import com.alquileres.api.repository.DepartamentoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoController {

    // Declaramos la dependencia hacia el repositorio
    private final DepartamentoRepository repository;

    // Constructor: Acá ocurre la Inyección de Dependencias
    public DepartamentoController(DepartamentoRepository repository) {
        this.repository = repository;
    }

    // Método para OBTENER todos los departamentos
    @GetMapping
    public List<Departamento> listarTodos() {
        return repository.findAll(); // Magia de JPA: hace un SELECT * FROM departamentos
    }

    // Método para CREAR un nuevo departamento
    @PostMapping
    public Departamento crear(@RequestBody Departamento departamento) {
        return repository.save(departamento); // Magia de JPA: hace un INSERT INTO
    }
}