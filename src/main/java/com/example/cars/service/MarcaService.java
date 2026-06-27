package com.example.cars.service;

import com.example.cars.model.Marca;
import com.example.cars.repository.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MarcaService {
    private final MarcaRepository repository;

    public MarcaService(MarcaRepository repository) { this.repository = repository; }

    public Marca create(Marca m) { return repository.save(m); }
    public List<Marca> list() { return repository.findAll(); }
    public Optional<Marca> findById(Long id) { return repository.findById(id); }
    public Marca update(Long id, Marca m) { m.setId(id); return repository.save(m); }
    public void delete(Long id) { repository.deleteById(id); }
}
