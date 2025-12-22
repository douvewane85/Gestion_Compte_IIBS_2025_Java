package com.iibs.repository;


import java.util.List;

import com.iibs.entity.Transaction;

public interface TransactionRepository {
      public int save(Transaction transaction);
      public List<Transaction> findAll(String numero);
}
