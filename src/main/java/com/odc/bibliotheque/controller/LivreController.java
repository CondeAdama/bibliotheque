package com.odc.bibliotheque.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.odc.bibliotheque.dto.LivreRequest;
import com.odc.bibliotheque.model.Livre;
import com.odc.bibliotheque.service.LivreService;

@RestController
@RequestMapping("/livres")
public class LivreController {
    private final LivreService service;

    public LivreController(LivreService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<Livre> add(@RequestBody LivreRequest request) {
        var livre = service.add(request);

        return new ResponseEntity<>(livre, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livre> findById(@PathVariable UUID id) {
        var livre = service.findById(id);

        return new ResponseEntity<>(livre, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id, @RequestBody LivreRequest request) {
        var livre = service.update(id, request);

        return new ResponseEntity<>(livre, HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        service.delete(id);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
