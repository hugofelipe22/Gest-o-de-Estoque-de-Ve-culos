package com.example.cars.service;

import com.example.cars.model.Modelo;
import com.example.cars.repository.ModeloRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ModeloService {
    private final ModeloRepository repository;

    public ModeloService(ModeloRepository repository) { this.repository = repository; }

    public Modelo create(Modelo m) { return repository.save(m); }
    public List<Modelo> list() { return repository.findAll(); }
    public Optional<Modelo> findById(Long id) { return repository.findById(id); }
    public Modelo update(Long id, Modelo m) { m.setId(id); return repository.save(m); }
    public void delete(Long id) { repository.deleteById(id); }
}
