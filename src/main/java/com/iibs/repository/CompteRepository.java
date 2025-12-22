package com.iibs.repository;


import java.util.List;
import java.util.Optional;

import com.iibs.entity.Compte;

public interface CompteRepository {
      public int save(Compte compte);
      public List<Compte> findAll();
      public Optional<Compte> findByNumero(String numero);
}
