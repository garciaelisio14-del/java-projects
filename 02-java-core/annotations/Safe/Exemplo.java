package Anotacoes.Safe;

import java.util.*;

public class Exemplo {
    @SafeVarargs /*é usada para suprimir avisos de segurança relacionados 
    ao uso de parâmetros variáveis (varargs) em métodos que usam tipos genéricos. 
    Só pode ser usada em métodos final, static, ou private.    
    */
    public final void metodoVarargs(List<String>... listas) {
        for (List<String> lista : listas) {
            System.out.println(lista);
        }
    }
}
