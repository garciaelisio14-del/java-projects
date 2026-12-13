/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.jdbc002;

import java.util.List;

/**
 *
 * @author elisiogarcia
 */
public interface AutorDAO {

    Autor buscarPorId(int id);

    List<Autor> listarTodos();

    boolean inserir(Autor autor);

    boolean actualizar(Autor autor);

    boolean remover(int id);
}
