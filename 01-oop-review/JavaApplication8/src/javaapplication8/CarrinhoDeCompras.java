/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication8;

/**
 *
 * @author elisiogarcia
 */

public class CarrinhoDeCompras {
    
    private double total = 0;
    
    public void adicionarProduto(Produto p){
        
          total += p.calcularSubtotal();
    }
    
    public void mostrarTotal(){
        System.out.println( "Total:" +this.total);
    }
}
