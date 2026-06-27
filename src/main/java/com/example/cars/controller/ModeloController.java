package com.example.cars.controller;

import com.example.cars.model.Modelo;
import com.example.cars.service.ModeloService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modelos")
public class ModeloController {
    private final ModeloService service;

    public ModeloController(ModeloService service) { this.service = service; }

    @GetMapping
    public List<Modelo> all() { return service.list(); }

    @PostMapping
    public ResponseEntity<Modelo> create(@RequestBody Modelo modelo) {
        return ResponseEntity.ok(service.create(modelo));
    }
}
