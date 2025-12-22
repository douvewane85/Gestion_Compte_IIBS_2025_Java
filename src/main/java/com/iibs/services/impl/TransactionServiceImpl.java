package com.iibs.services.impl;

import java.util.Arrays;
import java.util.List;

import com.iibs.entity.Transaction;
import com.iibs.entity.TypeTransaction;
import com.iibs.repository.CompteRepository;
import com.iibs.repository.TransactionRepository;
import com.iibs.services.TransactionService;

public class TransactionServiceImpl implements TransactionService{

    private TransactionRepository transactionRepository;
    private CompteRepository compteRepository;
    public TransactionServiceImpl(TransactionRepository transactionRepository, CompteRepository compteRepository) {
        this.transactionRepository = transactionRepository;
        this.compteRepository = compteRepository;
    }

    @Override
    public int addTransaction(Transaction transaction,String numeroCpte) {
          var OptCompte=compteRepository.findByNumero(numeroCpte);
    
         if (!OptCompte.isPresent()) {
              return 0;
         }
               var compte =OptCompte.get();
        
         if(transaction.getType()==TypeTransaction.DEPOT){
               compte.setSolde(transaction.getMontant()+ compte.getSolde());
         }else{
              if ( compte.getSolde()< transaction.getMontant()) {
                   return 0;
              }
             compte.setSolde(compte.getSolde() -transaction.getMontant());
         }

         transaction.setCompte(compte);
         transactionRepository.save(transaction);

         return 1;
    }

    @Override
    public List<Transaction> getTransactionsByNumCompte(String numero) {
       return transactionRepository.findAll(numero);
    }

    @Override
    public List<TypeTransaction> getAllTypeTransactions() {
         return Arrays.asList(TypeTransaction.values());
    }
    
}
