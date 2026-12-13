/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio;

/**
 *
 * @author elisiogarcia
 */
public class Vendedor extends Funcionario{
    
    private double comissao;
    
    public Vendedor(String nome, double salarioBase, double comissao) {
        super(nome, salarioBase);
        this.comissao = comissao;
    }
    
    @Override
    public double calcularSalario(){
        
        return this.salarioBase + this.comissao;
    }
}
