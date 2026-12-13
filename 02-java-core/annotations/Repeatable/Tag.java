package Anotacoes.Repeatable;


import java.lang.annotation.Repeatable;

@Repeatable(Tags.class) // permite que uma anotação seja aplicada várias vezes no mesmo elemento. Para isso, é necessário declarar um contêiner 
//para armazenar as anotações repetidas.
//Primeiro, declare a anotação repetível com o contêiner.
public @interface Tag {
    String valor();
}



