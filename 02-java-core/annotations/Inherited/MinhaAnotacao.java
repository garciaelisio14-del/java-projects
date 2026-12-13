package Anotacoes.Inherited;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Target;

@Inherited /*permite que uma anotação aplicada em uma classe seja herdada por subclasses. 
Funciona apenas em anotações de tipo (@Target(ElementType.TYPE)).
*/
@Target(ElementType.TYPE)
public @interface MinhaAnotacao {
    String valor() default "Herdada";
}

@MinhaAnotacao(valor = "Classe Pai")
class Pai {}

class Filho extends Pai {}
