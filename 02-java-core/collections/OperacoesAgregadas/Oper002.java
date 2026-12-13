import java.util.ArrayList;
import java.util.List;

public class Oper002 {
    public static void main(String[] args) {
        List<Pessoa> pessoas = new ArrayList<>();

        Pessoa.adicinar(pessoas);
        //Usando o metodo stream reduce(sum, min,max,count,averange...)
        //Integer total = pessoas.stream().mapToInt(Pessoa::getIdade).sum(); usando uma das operacoes do metodo reduce
        Integer total = pessoas.stream().mapToInt(Pessoa::getIdade).reduce(0, (a,b) -> a + b); // usando o proprio metodo reduce
        System.out.println(" Total de idades : " + total);
    }
}
