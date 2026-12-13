/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jdbc002;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author elisiogarcia
 */
public class AutorDAOPostgres implements AutorDAO{
    
    private Connection conexao;
    
    public AutorDAOPostgres(Connection conexao){
        this.conexao = conexao;
    }

    @Override
    public Autor buscarPorId(int id) {
       String sql = "Select * From authors WHERE authorID = ?";
       
        try(PreparedStatement ps = conexao.prepareStatement(sql) ){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Autor(rs.getInt("authorID"),
                        rs.getString("firstName"),
                        rs.getString("lastName")
                );
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar autor");
        }
    }

    @Override
    public List<Autor> listarTodos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean inserir(Autor autor) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean actualizar(Autor autor) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean remover(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
  
    
}
