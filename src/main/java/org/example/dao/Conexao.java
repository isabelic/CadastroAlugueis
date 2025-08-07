package org.example.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLClientInfoException;
import java.sql.SQLException;

public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3355/LOCADORA?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String SENHA = "mysqlPWstart";


    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL,USER,SENHA);

    }

}
