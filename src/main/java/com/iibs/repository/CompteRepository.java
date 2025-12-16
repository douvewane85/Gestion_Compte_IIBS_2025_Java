package com.iibs.repository;


import java.util.List;

import com.iibs.entity.Compte;

public interface CompteRepository {
      public int save(Compte compte);
      public List<Compte> findAll();
}
