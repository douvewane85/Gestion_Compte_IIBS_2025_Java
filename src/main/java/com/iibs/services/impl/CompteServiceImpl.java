package com.iibs.services.impl;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import com.iibs.entity.Compte;
import com.iibs.entity.TypeCompte;
import com.iibs.repository.CompteRepository;
import com.iibs.services.CompteService;

public class CompteServiceImpl implements CompteService {
    private CompteRepository compteRepository;
    private int compteurNumero=0;
    public CompteServiceImpl(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @Override
    public int addCompte(Compte compte){
        compte.setNumeroDeCompte(generateNumero());
        return compteRepository.save(compte);
    }

    @Override
    public List<Compte> getAllCompte() {
        return compteRepository.findAll();
    }

    private String generateNumero(){
         return "CPT" + String.format("%05d", compteurNumero++);
    }

    public List<TypeCompte> getAllTypeCompte(){
        return Arrays.asList(TypeCompte.values());
    }
    
}
