package com.iibs.core.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PostgreDatabase implements Database {

           private  String url = "jdbc:mysql://localhost:8889/gestion_banque_iibs";
           private String user = "root";
           private String password = "root";
          private  Connection connection=null;
    @Override
    public Connection getConnection() throws SQLException {
        if (connection==null) {
              connection = DriverManager.getConnection(url, user, password);
        }

          return connection;
    }

    @Override
    public void closeConnection() {
       if (connection != null) {
            try {
                connection.close();
                System.out.println("🔒 Connexion fermée.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
   
}
