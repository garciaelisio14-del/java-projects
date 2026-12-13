/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jdbc002;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author elisiogarcia
 */
public class JDBC002 {

    public static void main(String[] args) throws SQLException {
        /**
        
        Conexao conexao = new Conexao();
        AutorDAOPostgres act = new AutorDAOPostgres((Connection) conexao);
        
        act.buscarPorId(1); **/
        
        Conexao.conectar();
    }
}
