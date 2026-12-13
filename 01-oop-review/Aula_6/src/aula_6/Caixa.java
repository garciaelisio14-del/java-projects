/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_6;

/**
 *
 * @author elisiogarcia
 */
public class Caixa<T> {
    private T conteudo;
    
    public void guardar(T item){
        this.conteudo = item;
    }
    
    public T abrir(){
        return conteudo;
    }
}
