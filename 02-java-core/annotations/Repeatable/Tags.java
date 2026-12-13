package Anotacoes.Repeatable;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;


// Depois, crie o contêiner da anotação repetível.
@Target(ElementType.TYPE)
public @interface Tags {
    Tag[] value();
}
