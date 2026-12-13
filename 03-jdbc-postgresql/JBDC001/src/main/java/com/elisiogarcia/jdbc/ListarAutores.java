package com.elisiogarcia.jdbc;

import java.sql.*;

public class ListarAutores {
    private static final String URL = "jdbc:postgresql://localhost:5432/books";
    private static final String USER = System.getenv().getOrDefault("DB_USER", "postgres");
    private static final String PASS = System.getenv("DB_PASSWORD");

   public static void main(String[] args) {
        String sql = "SELECT authorID, firstName, lastName FROM authors ORDER BY lastName";

        try (Connection conexao = DriverManager.getConnection(URL,USER,PASS);
             Statement st = conexao.createStatement();
             ResultSet rs = st.executeQuery(sql)){

            while (rs.next()){
                int id = rs.getInt("authorID");
                String nome = rs.getString("firstName");
                String apelido = rs.getString("lastName");

                System.out.println(id + " - " + nome + " " + apelido);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao aceder á base de dados: " + e.getMessage());
        }
    }


}