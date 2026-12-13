/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_2;

/**
 *
 * @author elisiogarcia
 */
public class Animal {
    protected String nome;
    
    public Animal(String nome){
        this.nome = nome;
    }
    
    public void emitirSom(){
        System.out.println(nome + " faz um som generico.");
    }
    
    public void dormir(){
        System.out.println(nome + " Esta a dormir.");
    }
}
