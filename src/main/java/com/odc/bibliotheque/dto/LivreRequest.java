package com.odc.bibliotheque.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class LivreRequest {
    private String titre;
    private String auteur;
    private LocalDate date;
}
