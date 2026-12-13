package Strings.Metodos;

public class VariosMetodos {

        public static void main(String[] args) {
            String texto = "Olá, Mundo!";
    
            // Comprimento da String
            System.out.println("Comprimento: " + texto.length()); // Saída: 11
    
            // Converte para maiúsculas
            System.out.println("Maiúsculas: " + texto.toUpperCase()); // Saída: OLÁ, MUNDO!
    
            // Converte para minúsculas
            System.out.println("Minúsculas: " + texto.toLowerCase()); // Saída: olá, mundo!
    
            // Verifica se começa com um prefixo
            System.out.println("Começa com 'Olá': " + texto.startsWith("Olá")); // Saída: true
    
            // Verifica se termina com um sufixo
            System.out.println("Termina com 'Mundo!': " + texto.endsWith("Mundo!")); // Saída: true
    
            // Substring
            System.out.println("Substring: " + texto.substring(5, 10)); // Saída: Mundo
    
            // Índice de uma substring
            System.out.println("Índice de 'Mundo': " + texto.indexOf("Mundo")); // Saída: 5
    
            // Substituir caracteres ou substring
            System.out.println("Substituir: " + texto.replace("Mundo", "Java")); // Saída: Olá, Java!

            System.out.println("Acessar: " + texto.charAt(6)); // Saída : u!

            System.out.println("  : " + texto.trim()); // Saída : 


            // Dividir a string
            String[] partes = texto.split(", ");
            System.out.println("Partes: " + partes[0] + " e " + partes[1]); // Saída: Olá e Mundo!
        }
    
}
