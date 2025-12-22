package com.iibs.core.factory;

import com.iibs.core.database.Database;
import com.iibs.core.database.MysqlDatabase;
import com.iibs.core.database.PostgreDatabase;

public class DatabaseFactory {
     enum DatabaseName{
        Mysql,Postgree
     }
     private DatabaseFactory(){

     }

    private static  DatabaseName  defautDatabase=DatabaseName.Mysql;

    public static   Database createDatabase(){
         switch (defautDatabase) {
            case Mysql:
                  return new MysqlDatabase();
            case Postgree: 
                 return new PostgreDatabase();
            default:
                throw new Error("Type Database inconnu");
    
         }
     }
}
