package com.iibs.repository.impl;


import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.util.List;

import com.iibs.core.database.DatabaseImpl;
import com.iibs.entity.Transaction;
import com.iibs.repository.TransactionRepository;

public class TransactionRepositoryImpl implements TransactionRepository {

    @Override
    public int save(Transaction transaction) {
        try {
               
                 String sql = """
                   INSERT INTO comptes (numero_compte, type, solde,titulaire,create_at)
                        VALUES (?, ?, ?, ?,?)
                    """;
                   PreparedStatement ps =  DatabaseImpl.getConnection().prepareStatement(sql); 
                   
                  return ps.executeUpdate();//
            } catch (SQLException e) {
                System.out.println("Probleme de Connexion a la BD"+e);
            }
            return 0;
    }

    @Override
    public List<Transaction> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }
    
}
