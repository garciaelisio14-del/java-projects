/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_6;

import java.util.List;

/**
 *
 * @author elisiogarcia
 */
public class Utilitarios {
    public static <T> void imprimirLista(List<T> lista){
        for(T item : lista){
            System.out.println(item);
        }
    }
}
