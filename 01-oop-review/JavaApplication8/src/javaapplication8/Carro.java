/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication8;

/**
 *
 * @author elisiogarcia
 */
public class Carro {
    
    private String marca;
    private String modelo;
    private int velocidade;
    
    public Carro(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
        this.velocidade = 0;
    }
    
    public void acelerar(int incremento){
        this.velocidade += incremento;
        System.out.println(marca + " acelerou para " + velocidade + " km/h");
    }
    
    
     public void travar() {
        this.velocidade = 0;
        System.out.println(marca + " parou.");
    }

  
    public String getMarca() {
        return marca;
    }
    
}
