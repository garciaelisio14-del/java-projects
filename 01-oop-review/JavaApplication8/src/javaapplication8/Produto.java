/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication8;

/**
 *
 * @author elisiogarcia
 */
public class Produto {
    
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }
    
    public void adicionarUnidade(int qtd){
        this.quantidade += qtd;
    }
    
    public  double  calcularSubtotal(){
       
        return this.preco * quantidade;
    } 
}
