package com.riwi.demo.repositories;

import com.riwi.demo.models.Coder;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CoderRepository implements ICoderRepository {
    private List<Coder> coders = new ArrayList<>();

    @Override
    public List<Coder> findAll() { return coders; }

    @Override
    public void save(Coder coder) {
        boolean exists = coders.stream()
                .anyMatch(c-> c.getId().equals(coder.getId()));

        if (exists){
            throw new RuntimeException("Coder with id " + coder.getId() + " already exists");
        }
        coders.add(coder);
    }

    @Override
    public Coder findById(String id) {
        return coders.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void delete(Coder coder) { coders.remove(coder); }
}