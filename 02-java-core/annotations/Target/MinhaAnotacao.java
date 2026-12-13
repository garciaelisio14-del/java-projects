package Anotacoes.Target;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
public @interface MinhaAnotacao {
    String valor();
}
