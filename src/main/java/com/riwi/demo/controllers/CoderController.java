package com.riwi.demo.controllers;

import com.riwi.demo.models.Coder;
import com.riwi.demo.services.CoderService;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coders")
public class CoderController {

    private final CoderService service;

    public CoderController(CoderService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Coder>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coder> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<Coder> create(@RequestBody Coder coder) {
        return ResponseEntity.status(201).body(service.create(coder));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coder> update(@PathVariable String id, @RequestBody Coder coder) {
        return ResponseEntity.ok(service.update(id, coder));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}