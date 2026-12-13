/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula_4;

// Tratamento de Excecoes

import java.util.InputMismatchException;
import java.util.Scanner;


/**
 *
 * @author elisiogarcia
 */
public class Aula_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada = new Scanner(System.in);
        
        try{
            System.out.println(" Insira um numero: ");
            int numero = entrada.nextInt();
            System.out.print(numero);
        }catch(InputMismatchException e){
            System.out.println("Erro: isso nao e um numero valido!");
        }
    }
    
}
