package com.iibs.entity;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Compte {
    private int id;
    private String numeroDeCompte;
    private double solde; 
    private LocalDate createAt;
    private String titulaire;
    private TypeCompte type;
}
