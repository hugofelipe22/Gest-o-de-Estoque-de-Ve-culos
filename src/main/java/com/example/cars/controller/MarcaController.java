package com.example.cars.controller;

import com.example.cars.model.Marca;
import com.example.cars.service.MarcaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {
    private final MarcaService service;

    public MarcaController(MarcaService service) { this.service = service; }

    @GetMapping
    public List<Marca> all() { return service.list(); }

    @PostMapping
    public ResponseEntity<Marca> create(@RequestBody Marca marca) {
        return ResponseEntity.ok(service.create(marca));
    }
}
