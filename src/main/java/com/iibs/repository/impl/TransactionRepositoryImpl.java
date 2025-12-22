package com.iibs.repository.impl;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.iibs.core.database.DatabaseImpl;
import com.iibs.entity.Transaction;
import com.iibs.entity.TypeTransaction;
import com.iibs.repository.TransactionRepository;

public class TransactionRepositoryImpl implements TransactionRepository {

 
     public TransactionRepositoryImpl(){
  
     }
    @Override
    public int save(Transaction transaction) {
          
        try {
              DatabaseImpl.getConnection().setAutoCommit(false); //Demarre la transaction 
                String sql = """
                 INSERT INTO transactions (compte_id, type, montant)
                  VALUES (?, ?, ?)
                  """;
                PreparedStatement ps = DatabaseImpl.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
                ps.setInt(1, transaction.getCompte().getId());
                ps.setString(2, transaction.getType().name());
                ps.setDouble(3, transaction.getMontant());
                ps.executeUpdate();

                  String sql1 = """
                    UPDATE comptes
                    SET solde = ?
                    WHERE numero_compte = ?
                   """;
                 ps = DatabaseImpl.getConnection().prepareStatement(sql1);

                ps.setDouble(1, transaction.getCompte().getSolde());
                ps.setString(2, transaction.getCompte().getNumeroDeCompte());
                ps.executeUpdate();
                DatabaseImpl.getConnection().commit(); // Validation
                return 1;
        } catch (SQLException e) {
             try {
                //Annulation des requetes deja executees
                DatabaseImpl.getConnection().rollback();
              } catch (SQLException e1) {
                e1.printStackTrace();
             }
                // Annu
            throw new RuntimeException("Erreur insertion compte", e);
        }
    }

    @Override
    public List<Transaction> findAll(String numero) {
           List<Transaction> transactions = new ArrayList<>();

         String sql = """
            SELECT * FROM transactions t
               JOIN comptes c 
                ON c.id=t.compte_id
               WHERE numero_compte = ?
           """;

          try (PreparedStatement ps = DatabaseImpl.getConnection().prepareStatement(sql)) {
            ps.setString(1, numero);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    transactions.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lecture transactions", e);
        }

        return transactions;
    }

       private Transaction mapRow(ResultSet rs) throws SQLException {
             Transaction transaction = new Transaction();
             transaction.setId(rs.getInt("id"));
             transaction.setType(TypeTransaction.valueOf(rs.getString("type")));
             transaction.setMontant(rs.getDouble("montant"));
             return transaction;
       }
    
}
