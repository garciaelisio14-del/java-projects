package Anotacoes.Override;

public class Anim {
    public static void main(String[] args) {
        Animal animal = new Animal();

        animal.emitirSom();

        Animal.Cachorro animal1 = animal.new Cachorro();

        animal1.emitirSom();
        
    }
}
