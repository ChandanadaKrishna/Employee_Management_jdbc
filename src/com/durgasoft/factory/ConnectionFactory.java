package com.durgasoft.factory;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
    private static Connection connection;
    static {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            connection= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","system","tiger");

        }catch (Exception exception){
            exception.printStackTrace();
        }
    }
    public static Connection getConnection() {
        return connection;
    }
    public void cleanup(){
        try {
            connection.close();
        }catch (Exception exception){
            exception.printStackTrace();
        }
    }
}
