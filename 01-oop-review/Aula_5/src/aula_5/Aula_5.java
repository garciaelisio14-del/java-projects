/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula_5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

//Colecoes -> List, Set e Map;

/**
 *
 * @author elisiogarcia
 */
public class Aula_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        /**
         List
        List<String> nomes = new ArrayList<>();
        
        nomes.add("Elisio");
        nomes.add("Ana");
        nomes.add("Elisio");
        
        /**
        System.out.println(nomes);
        System.out.println(nomes.get(0));
        System.out.println(nomes.size());
        nomes.remove("Ana");
        System.out.println(nomes.contains("Elisio"));
        
        
        
         Set
        Set<String> emails = new HashSet<>();
        
        emails.add("elisiogarcia@gmail");
        emails.add("elisiogarcia@gmail");
        
        System.out.println(emails);
        System.out.println(emails.size());
        
        
        Map<String, Double> precos = new HashMap<>();
        
        precos.put("Arroz", 21000.0);
        precos.put("Oleo", 8500.0);
        precos.put("Arroz", 22000.0);
        
        System.out.println(precos);
        System.out.println(precos.get("Arroz"));
        System.out.println(precos.containsKey("Oleo"));
        
        for (String nome : nomes) {
            System.out.println(nome);
        }
        
        for (Map.Entry<String, Double> entrada : precos.entrySet()) {
            System.out.println(entrada.getKey() + ": " + entrada.getValue());
        }
        
        **/
        
        Map<String, Aluno> aluno = new LinkedHashMap<>();
        
        aluno.put("AYX", new Aluno("Elisio",19.0));
        aluno.put("WZX", new Aluno("Garcia",20.0));
        aluno.put("KXY", new Aluno("Augusto",18.0));
        
        List<Double> notas = new LinkedList<>();
        
        for (Map.Entry<String, Aluno> al : aluno.entrySet()) {
            Aluno a = al.getValue();
            System.out.println("Numero : " + al.getKey() + " Nome:" + a.getNome() + " Nota: " + a.getNota());
            notas.add(a.getNota());            
        }
        double soma = 0;
        for (Double nota : notas) {
            soma += nota;
        }
        double media = soma / notas.size();
        
        System.out.println("Media da turma: " + media);
    }
        
}
