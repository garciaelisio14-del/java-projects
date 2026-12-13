/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_3;

/**
 *
 * @author elisiogarcia
 */
public abstract class Forma {
    protected String cor;
    
    public Forma(String cor){
        this.cor = cor;
    }
    
    public abstract double calcularArea();
    
    public void mostrarCor(){
        System.out.println("Cor:" + cor);
    }
}
