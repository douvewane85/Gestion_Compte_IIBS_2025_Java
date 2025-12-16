package com.iibs.repository.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.iibs.core.Database;
import com.iibs.entity.Compte;
import com.iibs.entity.TypeCompte;
import com.iibs.repository.CompteRepository;

public class CompteRepositoryImpl implements CompteRepository {
    private Database database;  
    public CompteRepositoryImpl(Database database) {
        this.database = database;
    }

    @Override
    public int save(Compte compte)  {
      
            try {
               
                 String sql = """
                   INSERT INTO comptes (numero_compte, type, solde,titulaire,create_at)
                        VALUES (?, ?, ?, ?,?)
                    """;
                   PreparedStatement ps =  this.database.getConnection().prepareStatement(sql); 

                    ps.setString(1, compte.getNumeroDeCompte());
                    ps.setString(2, compte.getType().name());
                    ps.setDouble(3, compte.getSolde());
                    ps.setString(4, compte.getTitulaire());
                    ps.setDate(5,Date.valueOf(LocalDate.now()));
                  return ps.executeUpdate();//
            } catch (SQLException e) {
                System.out.println("Probleme de Connexion a la BD"+e);
            }
            return 0;
        
    }

    @Override
    public List<Compte> findAll() {
           List<Compte>  comptes =new ArrayList<>();
            try {
                 
                   String sql = """
                       Select * from comptes 
                    """;
                  PreparedStatement ps =  this.database.getConnection().prepareStatement(sql); 
                   ResultSet rs= ps.executeQuery();
                   while (rs.next()) {
                        Compte compte = new Compte();
                        compte.setId(rs.getInt("id"));
                        compte.setNumeroDeCompte(rs.getString("numero_compte"));
                        compte.setSolde(rs.getDouble("solde"));
                        compte.setType(TypeCompte.valueOf(rs.getString("type")));
                        compte.setTitulaire(rs.getString("titulaire"));
                        compte.setCreateAt(LocalDate.parse(rs.getString("create_at")));
                        comptes.add(compte);
                   }
 
            } catch (SQLException e) {
                System.out.println("Probleme de Connexion a la BD"+e);
            }
            return comptes;
    }
    
}
