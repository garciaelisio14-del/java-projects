public class Operacao {
    private Integer somar;
    private Integer somando;

   public Operacao(Integer somar, Integer somando){
        this.somar = somar;
        this.somando = somando;
    }



    public Integer getSomar() {
        return somar;
    }

    public void setSomar(Integer somar) {
        this.somar = somar;
    }

    public Integer getSomando() {
        return somando;
    }

    public void setSomando(Integer somando) {
        this.somando = somando;
    }

    public Integer somartorio(){
        return this.somar + this.somando;
    }

    @Override
    public String toString() {
        return "{" + somar + " + " + somando + " = " + somartorio() + "}";
    }

}
