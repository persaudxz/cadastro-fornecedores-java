package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:postgresql://localhost:5432/fornecedores";
        String usuario = "postgres";
        String senha = "q1,w2,e3,";

        return DriverManager.getConnection(url, usuario, senha);
    }
}