package com.iibs.core.factory;

import com.iibs.repository.impl.CompteRepositoryImpl;
import com.iibs.repository.impl.TransactionRepositoryImpl;

public class RepositoryFactory {

  
    private  RepositoryFactory(){

    }

    public static Object createRepository(EntityType entity){
      switch (entity) {
        case Compte:
              return new CompteRepositoryImpl(DatabaseFactory.createDatabase());
       case  Transaction : 
            return new TransactionRepositoryImpl();
        default:
           throw new Error("Type Repository inconnu");
      }
    }
}
