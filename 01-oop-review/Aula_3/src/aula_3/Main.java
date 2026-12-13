/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula_3;

import aula_3.Exercicio.Estagiario;
import aula_3.Exercicio.Funcionario;
import aula_3.Exercicio.Gerente;
import aula_3.Exercicio.Pagavel;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author elisiogarcia
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        /**
        Forma c = new Circulo("vermelho",5);
        Forma r = new Retangulo("Cinza", 40, 60);
        
        System.out.println("Area do circulo: " + c.calcularArea());
        System.out.println("Area do retangulo: " + r.calcularArea());
                
        **/
        
        ArrayList<Pagavel> func = new ArrayList<>();
        
        Scanner entrada = new Scanner(System.in);
        
        /***
        
        func.add(new Gerente("Elisio Garcia",10000));
        func.add(new Estagiario("Augusto",1000)); **/
        
        System.out.println(" Insira o nome do Gerente :");
        String nome = entrada.nextLine();
        
        System.out.println(" Insira o valor do pagamento :");
        Double salario = entrada.nextDouble();
        
        func.add(new Gerente(nome, salario));
        
        for (Pagavel p : func) {
            System.out.println(p.calcularPagamento());
        }
    }
    
}
