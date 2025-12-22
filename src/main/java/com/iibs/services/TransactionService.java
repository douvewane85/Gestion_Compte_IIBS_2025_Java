package com.iibs.services;

import java.util.List;

import com.iibs.entity.Transaction;
import com.iibs.entity.TypeTransaction;

public interface TransactionService {

     public int addTransaction(Transaction transaction,String numeroCpte);
      public List<Transaction> getTransactionsByNumCompte(String numero );
       public List<TypeTransaction> getAllTypeTransactions();
}
