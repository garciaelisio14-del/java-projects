/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_2;

/**
 *
 * @author elisiogarcia
 */
public class Cachorro extends Animal{
    
    public Cachorro(String nome) {
        super(nome);
    }
    
    @Override
    public void emitirSom(){
        System.out.println(nome + " diz: Au au!");
    }
}
