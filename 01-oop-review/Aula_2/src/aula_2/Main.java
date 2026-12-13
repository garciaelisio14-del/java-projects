/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula_2;

import Exercicio.Funcionario;
import Exercicio.Gerente;
import Exercicio.Vendedor;
import java.util.*;

/**
 *
 * @author elisiogarcia
 */

//Herança e Polimorfismo

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /**
         * 
         *  Animal a1 = new Cachorro("Rex");
            Animal a2 = new Gato("Mimi");
        
            a1.emitirSom();
            a2.emitirSom();
        
            a2.dormir();
         */
        
        ArrayList<Funcionario> funcionarios = new ArrayList<Funcionario>();

        funcionarios.add(new Gerente("Elísio", 50000, 15000));
        funcionarios.add(new Vendedor("Ana", 40000, 8000));

        for (Funcionario f : funcionarios) {
            System.out.println(f.nome + " ganha: " + f.calcularSalario() + " kz");
        }
    }
    
}
