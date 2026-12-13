public class MinhaExcecao0 extends Exception{
    private int codigoErro;


    public  MinhaExcecao0 (String mensagem, int codigoErro) {
        super(mensagem);
        this.codigoErro = codigoErro;
    }

    public int getCodigoErro() {
        return codigoErro;
    }

    @Override
    public String toString(){
        return "Erro " + codigoErro + ":" + getMessage();
    }
}
