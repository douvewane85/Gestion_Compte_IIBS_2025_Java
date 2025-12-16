package com.iibs.services;

import java.util.List;

import com.iibs.entity.Compte;
import com.iibs.entity.TypeCompte;

public interface CompteService {
      public int addCompte(Compte compte);
      public List<Compte> getAllCompte();
       public List<TypeCompte> getAllTypeCompte();
}
