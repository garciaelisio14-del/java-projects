/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_3.Exercicio;

/**
 *
 * @author elisiogarcia
 */
public abstract class Funcionario implements Pagavel{
    public String nome;
    protected double salarioBase;
    
    public Funcionario(String nome, double salarioBase){
        this.nome = nome;
        this.salarioBase = salarioBase;
    }
    
    public abstract double calcularBonus();
    
    @Override
    public double calcularPagamento(){
        
        return this.salarioBase + calcularBonus();
    }
}
