package com.iibs.core.factory;


import com.iibs.repository.CompteRepository;
import com.iibs.services.impl.CompteServiceImpl;

public class ServiceFactory {
      private  ServiceFactory(){

      }

   public static Object createService(EntityType entity)  {
       switch (entity) {
        case Compte:
             return new CompteServiceImpl((CompteRepository)RepositoryFactory.createRepository(entity));
       
        default:
                  throw new Error("Type Repository inconnu");
       }
   } 
}
