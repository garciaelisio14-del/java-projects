/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication8;

import java.io.IOException;

/**
 *
 * @author elisiogarcia
 */
public class ContaBancaria {
    
    private String titular;
    private double saldo;
    
    public ContaBancaria(String titular){
        this.titular = titular;
        this.saldo = 0;
    }
    
    public void depositar(double valor){
        saldo += valor;
    }
    
    /**
    public void levantar(double valor){
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Levantamento de " + valor + " realizado.Saldo atual: " + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
     * @param valor
     **/
    
  
    
    public void consultarSaldo(){
        System.out.println("O saldo do titular " + this.titular + " = " + this.saldo + "kz");
    }
}
