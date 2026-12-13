package Anotacoes.Deprecated;

class Exemplo {

    public static void main(String[] args) {
        Exemplo exemplo = new Exemplo();
        //exemplo.metodoAntigo();
    }

    @Deprecated // Indica que um metodo ou classe não deve ser mais usado e pode ser removido em futuras versoes;
    public void metodoAntigo() {
        System.out.println("Este método é antigo.");
    }
}
