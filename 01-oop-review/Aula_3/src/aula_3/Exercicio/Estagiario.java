/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_3.Exercicio;

/**
 *
 * @author elisiogarcia
 */
public class Estagiario extends Funcionario{
    
    public Estagiario(String nome, double salarioBase){
        super(nome,salarioBase);
    }
    
    @Override
    public double calcularBonus() {
        
        return 0;
    }
    
}
