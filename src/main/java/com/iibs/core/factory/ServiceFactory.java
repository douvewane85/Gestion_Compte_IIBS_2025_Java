package com.iibs.core.factory;


import com.iibs.entity.TypeTransaction;
import com.iibs.repository.CompteRepository;
import com.iibs.repository.TransactionRepository;
import com.iibs.services.impl.CompteServiceImpl;
import com.iibs.services.impl.TransactionServiceImpl;

public class ServiceFactory {
      private  ServiceFactory(){

      }

   public static Object createService(EntityType entity)  {
       switch (entity) {
        case Compte:
             return new CompteServiceImpl((CompteRepository)RepositoryFactory.createRepository(entity));
       case Transaction: 
           return new TransactionServiceImpl(
               (TransactionRepository) RepositoryFactory.createRepository(entity),
               (CompteRepository)RepositoryFactory.createRepository(EntityType.Compte)
           );
        default:
                  throw new Error("Type Repository inconnu");
       }
   } 
}
