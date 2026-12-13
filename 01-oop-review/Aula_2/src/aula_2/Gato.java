/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_2;

/**
 *
 * @author elisiogarcia
 */
public class Gato extends Animal{
    
    public Gato(String nome) {
        super(nome);
    }
    
    @Override
    public void emitirSom(){
        System.out.println(nome + " diz: Miau!");
    }
}
