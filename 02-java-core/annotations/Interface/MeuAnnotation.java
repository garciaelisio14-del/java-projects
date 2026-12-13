package Anotacoes.Interface;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME) // Criacao da sua própria annotation
@Target(ElementType.METHOD)
public @interface MeuAnnotation {
    String valor() default "valor padrão";
}
