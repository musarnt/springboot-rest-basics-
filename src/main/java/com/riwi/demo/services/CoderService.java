package com.riwi.demo.services;

import com.riwi.demo.models.Coder;
import com.riwi.demo.repositories.ICoderRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CoderService {
    private final ICoderRepository repository;

    public CoderService(ICoderRepository repository) {
        this.repository = repository;
    }

    public List<Coder> getAll() {
        return repository.findAll();
    }

    public Coder getById(String id) {
        Coder coder = repository.findById(id);
        if (coder == null) throw new RuntimeException("Coder con id " + id + " no existe");
        return coder;
    }

    public Coder create(Coder coder) {
        if (coder.getName() == null || coder.getName().isEmpty()) {
            throw new RuntimeException("El nombre es obligatorio");
        }
        repository.save(coder);
        return coder;
    }

    public Coder update(String id, Coder coder) {
        Coder existing = repository.findById(id);
        if (existing == null) throw new RuntimeException("Coder con id " + id + " no existe");
        existing.setName(coder.getName());
        existing.setClan(coder.getClan());
        return existing;
    }

    public Coder delete(String id) {
        Coder existing = repository.findById(id);
        if (existing == null) throw new RuntimeException("Coder con id " + id + " no existe");
        repository.delete(existing);
        return existing;
    }
}