/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aula_6;

/**
 *
 * @author elisiogarcia
 */
public class Par<K, V> {
    private K chave;
    private V valor;
    
    public Par(K chave, V valor){
        this.chave = chave;
        this.valor = valor;
    }
    
    public K getChave(){return chave;}
    public V getValor(){return valor;}
}
