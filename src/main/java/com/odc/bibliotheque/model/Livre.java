package com.odc.bibliotheque.model;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Livre {
    @Id @GeneratedValue(strategy=GenerationType.UUID)
    private UUID id;
    private String titre;
    private LocalDate date;
    private String auteur;

    public Livre(String titre, String auteur, LocalDate date) {
        this.titre = titre;
        this.auteur = auteur;
        this.date = date;
    }
}
