package com.odc.bibliotheque.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.odc.bibliotheque.dto.LivreRequest;
import com.odc.bibliotheque.model.Livre;
import com.odc.bibliotheque.repository.LivreRepository;

@Service
public class LivreService {
    private  final LivreRepository repository;

    public LivreService(LivreRepository repository) {
        this.repository = repository;
    }

    public Livre add(LivreRequest request) {
        var livre = new Livre(request.getTitre(), request.getAuteur(), request.getDate());
        return repository.save(livre);
    }

    public List<Livre> findAll() {
        return repository.findAll();
    }

    public Livre findById(UUID id) {
        
        return repository.findById(id).orElse(null);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    public Livre update(UUID id, LivreRequest request) {
        var livre = findById(id);
        if(livre == null) {
            throw new RuntimeException("Livre non trouvé !");
        }

        livre.setTitre(request.getTitre());
        livre.setAuteur(request.getAuteur());
        livre.setDate(request.getDate());

        return repository.save(livre);
    }
}
