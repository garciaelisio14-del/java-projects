/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_6;

/**
 *
 * @author elisiogarcia
 */
public class CaixaNumerica<T extends Number> {
    private T numero;
    
    public void guardar(T numero){
        this.numero = numero;
    }
    
    public double dobro(){
        return numero.doubleValue() * 2;
    }
}
