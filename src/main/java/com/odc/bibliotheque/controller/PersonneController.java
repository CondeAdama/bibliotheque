package com.odc.bibliotheque.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.odc.bibliotheque.dto.PersonneRequest;
import com.odc.bibliotheque.model.Personne;
import com.odc.bibliotheque.repository.PersonneRepository;

@RestController
@RequestMapping("/personnes")
public class PersonneController {
    private final PersonneRepository repo = new PersonneRepository();

    @PostMapping
    public ResponseEntity<Personne> add(@RequestBody PersonneRequest request) {
        var personne = repo.add(request);

        return new ResponseEntity<>(personne, HttpStatus.CREATED); 
    }


    @GetMapping
    public ResponseEntity<?> findAll() {
        var liste = repo.findAll();
        // return ResponseEntity.ok(liste);

        // return new ResponseEntity<>(liste, HttpStatus.OK);

        return ResponseEntity.status(HttpStatus.OK).body(liste);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Personne> findById(@PathVariable UUID id) {
        var personne = repo.findById(id);

        return ResponseEntity.ok(personne);
    }

     @DeleteMapping("/{id}")
     public ResponseEntity<?> delete(@PathVariable UUID id) {
        repo.delete(id);
        
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
     }

}
