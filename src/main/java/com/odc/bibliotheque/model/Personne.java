package com.odc.bibliotheque.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import lombok.Data;

@Data
public class Personne {
    private UUID id;
    private String name;
    private String telephone;
    private List<Livre> livres;


    public Personne(String name, String telephone) {
        this.id = UUID.randomUUID();
        this.livres = new ArrayList<>();
        this.name = name;
        this.telephone = telephone;
    }
}
