package com.example.cars.controller;

import com.example.cars.model.Veiculo;
import com.example.cars.service.VeiculoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {
    private final VeiculoService service;

    public VeiculoController(VeiculoService service) { this.service = service; }

    @GetMapping
    public List<Veiculo> all() { return service.list(); }

    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> get(@PathVariable Long id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Veiculo> create(@RequestBody Veiculo v) {
        Veiculo created = service.create(v);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Veiculo> update(@PathVariable Long id, @RequestBody Veiculo v) {
        return service.findById(id).map(existing -> ResponseEntity.ok(service.update(id, v)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Veiculo> search(
            @RequestParam(required = false) Long marcaId,
            @RequestParam(required = false) Long modeloId,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) Integer ano,
            @RequestParam(required = false) Boolean disponivel
    ) {
        return service.filter(marcaId, modeloId, minPrice, maxPrice, ano, disponivel);
    }
}
