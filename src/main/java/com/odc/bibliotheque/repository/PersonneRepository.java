package com.odc.bibliotheque.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.odc.bibliotheque.dto.PersonneRequest;
import com.odc.bibliotheque.model.Personne;

public class PersonneRepository {
    private final List<Personne> personnes = new ArrayList<>();

    public Personne add(PersonneRequest request) {
        var personne = new Personne(request.getName(), request.getTelephone());

        this.personnes.add(personne);

        return personne;
    }

    public List<Personne> findAll() {
        return this.personnes;
    }

    public Personne findById(UUID id) {
        return this.personnes.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    public void delete(UUID id) {
        var personne = findById(id);
        if(personne == null) {
            throw new RuntimeException("Personne non trouvée !");
        }

        personnes.remove(personne);
    }

    public Personne update(UUID id, PersonneRequest request) {
        var personne = findById(id);
        if(personne == null) {
            throw new RuntimeException("Personne non trouvée !");
        }

        this.personnes.remove(personne);

        personne.setName(request.getName());
        personne.setTelephone(request.getTelephone());

        personnes.add(personne);

        return personne;
    }


    // public Personne addBooks(UUID id, UUID idLivre ) {
    //     var livre = livreRepository.findById(idLivre);
    //     if(livre == null) {
    //         throw new RuntimeException("Livre non trouvé !");
    //     }

    //     var personne = findById(id);
    //     if(personne == null) {
    //         throw new RuntimeException("Personne non trouvé !");
    //     }

    //     if(personne.getLivres() == null) {
    //         personne.setLivres(new ArrayList<>());
    //     }

    //     personnes.remove(personne);

    //     personne.getLivres().add(livre);

    //     personnes.add(personne);

    //     return personne;
    // }
}
