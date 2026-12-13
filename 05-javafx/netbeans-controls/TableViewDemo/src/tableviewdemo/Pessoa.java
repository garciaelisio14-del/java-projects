/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tableviewdemo;

import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author elisiogarcia
 */
public class Pessoa {
    private final SimpleStringProperty nome;
    private final SimpleStringProperty apelido;
    private final SimpleStringProperty email;
    
    private Pessoa(String nome, String apelido, String email){
        this.nome = new SimpleStringProperty(nome);
        this.apelido = new SimpleStringProperty(apelido);
        this.email = new SimpleStringProperty(email);
    }

    public String getNome() {return nome.get();}
    public void setNome(String s ){nome.set(s);}

    public String getApelido() {return apelido.get();}
     public void setApelido(String s ){apelido.set(s);}

    public String getEmail() {return email.get();}
    public void setEmail(String s){email.set(s);}
    
    
    
}
