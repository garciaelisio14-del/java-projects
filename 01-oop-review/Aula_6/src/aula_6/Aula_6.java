/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula_6;

//Generis

import Exercicio.Pilha;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author elisiogarcia
 */
public class Aula_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        /**
        Caixa<String> caixa = new Caixa<>();
        caixa.guardar("Documento");
        String s = caixa.abrir();
        
        System.out.println(s);
        
        Par<String, Double> item = new Par<>("Arroz",21000.0);
        System.out.println(item.getChave() + ": " + item.getValor());
        
        CaixaNumerica<Double> n = new CaixaNumerica<>();
        n.guardar(500.0);   
        System.out.println(n.dobro()); **/
        
        Pilha<String> lifo = new Pilha<>();
        lifo.empilhar("Elisio");
        lifo.empilhar("Garcia");
        
        System.out.println("Topo: " + lifo.topo());
        System.out.println("Desempilhou: " + lifo.desempilhar());
        System.out.println("Vazia?" + lifo.estaVazia());
        

       
    }
    
}
