/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jdbc002;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author elisiogarcia
 */
public class Conexao {
    private static final String url = "jdbc:postgresql://localhost:5432/books";
    private static final String user = System.getenv().getOrDefault("DB_USER", "postgres");
    private static final String pass = System.getenv("DB_PASSWORD");
    
    public static Connection conectar()throws SQLException{
        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            
            System.out.println("Conectado ao banco de dados!");
            return con;
            
        } catch (SQLException e) {
            System.out.println("Erro ao conectar o banco de dados" + e.getMessage());
        }
        return null;
    }    
}
