package com.example.cars.service;

import com.example.cars.model.Marca;
import com.example.cars.model.Modelo;
import com.example.cars.model.Veiculo;
import com.example.cars.repository.VeiculoRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {
    private final VeiculoRepository repository;

    @PersistenceContext
    private EntityManager em;

    public VeiculoService(VeiculoRepository repository) { this.repository = repository; }

    public Veiculo create(Veiculo v) { return repository.save(v); }
    public List<Veiculo> list() { return repository.findAll(); }
    public Optional<Veiculo> findById(Long id) { return repository.findById(id); }
    public Veiculo update(Long id, Veiculo v) {
        Veiculo existing = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado"));
        existing.setId(id);

        if (v.getModelo() != null && v.getModelo().getId() != null) {
            existing.setModelo(v.getModelo());
        }
        if (v.getAno() != null) {
            existing.setAno(v.getAno());
        }
        if (v.getCor() != null && !v.getCor().isBlank()) {
            existing.setCor(v.getCor());
        }
        if (v.getPreco() != null) {
            existing.setPreco(v.getPreco());
        }
        if (v.getQuilometragem() != null) {
            existing.setQuilometragem(v.getQuilometragem());
        }
        if (v.getStatus() != null && !v.getStatus().isBlank()) {
            existing.setStatus(v.getStatus());
        }
        if (v.getDisponivel() != null) {
            existing.setDisponivel(v.getDisponivel());
        }

        return repository.save(existing);
    }
    public void delete(Long id) { repository.deleteById(id); }

    public List<Veiculo> filter(Long marcaId, Long modeloId, BigDecimal minPrice, BigDecimal maxPrice, Integer ano, Boolean disponivel) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Veiculo> cq = cb.createQuery(Veiculo.class);
        Root<Veiculo> root = cq.from(Veiculo.class);
        Join<Veiculo, Modelo> modeloJoin = root.join("modelo");
        Join<Modelo, Marca> marcaJoin = modeloJoin.join("marca");

        List<Predicate> predicates = new ArrayList<>();
        if (marcaId != null) predicates.add(cb.equal(marcaJoin.get("id"), marcaId));
        if (modeloId != null) predicates.add(cb.equal(modeloJoin.get("id"), modeloId));
        if (minPrice != null) predicates.add(cb.greaterThanOrEqualTo(root.get("preco"), minPrice));
        if (maxPrice != null) predicates.add(cb.lessThanOrEqualTo(root.get("preco"), maxPrice));
        if (ano != null) predicates.add(cb.equal(root.get("ano"), ano));
        if (disponivel != null) predicates.add(cb.equal(root.get("disponivel"), disponivel));

        cq.where(predicates.toArray(new Predicate[0]));
        return em.createQuery(cq).getResultList();
    }
}
