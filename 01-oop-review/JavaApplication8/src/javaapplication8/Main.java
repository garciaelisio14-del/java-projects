/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication8;

/**
 *
 * @author elisiogarcia
 */

public class Main {
    public static void main(String[] args) {
        /** Criar objetos (instâncias) da classe Carro
        Carro carro1 = new Carro("Toyota", "Corolla");
        Carro carro2 = new Carro("Honda", "Civic");

        carro1.acelerar(50);
        carro2.acelerar(30);
        carro1.travar(); */
        
        /**
        ContaBancaria conta = new ContaBancaria("Elisio");
        
        conta.depositar(10000);
        
        conta.levantar(25000);
        
        conta.consultarSaldo(); **/
        
        Produto pro = new Produto("Arroz", 21000);
        Produto pro1 = new Produto("Massa", 2200);
        
        pro.adicionarUnidade(2);      
        System.out.println(pro.calcularSubtotal());
        
        pro1.adicionarUnidade(3);
        
        
        CarrinhoDeCompras cp = new CarrinhoDeCompras();
        cp.adicionarProduto(pro);
        
        cp.adicionarProduto(pro1);
        
        cp.mostrarTotal();
    }
}
