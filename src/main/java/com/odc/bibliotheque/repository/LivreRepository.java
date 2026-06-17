package com.odc.bibliotheque.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.odc.bibliotheque.model.Livre;


public interface  LivreRepository extends JpaRepository<Livre, UUID> {
    
}
