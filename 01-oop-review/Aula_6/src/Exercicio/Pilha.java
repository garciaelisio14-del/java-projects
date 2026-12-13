/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author elisiogarcia
 */
public class Pilha<T> {
    private List<T> itens = new ArrayList<>();
    
    public void empilhar(T item){
        this.itens.add(item);
    }
    
    public T desempilhar(){
        return this.itens.remove(itens.size() - 1);
    }
    
    public T topo(){
        return this.itens.get(itens.size() - 1);
    } 
    
    public boolean estaVazia(){
       return itens.isEmpty();
    }
}
