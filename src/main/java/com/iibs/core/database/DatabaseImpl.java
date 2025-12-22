package com.iibs.core.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseImpl {
        private   final static  String url = "jdbc:mysql://localhost:8889/gestion_banque_iibs";
        private   final static String user = "root";
        private   final static  String password = "root";
        private static   Connection connection=null;
    private DatabaseImpl(){

   }
    public static Connection getConnection() throws SQLException {
        if (connection==null) {
              connection = DriverManager.getConnection(url, user, password);
        }

          return connection;
    }


    public static void closeConnection() {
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
