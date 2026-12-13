package Anotacoes.Override;


/* Anotacoes de Padores Java
 * @Override : Indica que um metodo sobrescreve outro metodo da superclasse; 
 */
class Animal {
    public void emitirSom() {
        System.out.println("Som de animal");
    }


    class Cachorro extends Animal {
        @Override
        public void emitirSom() {
            
            System.out.println("Latido");
        }
    }
}




