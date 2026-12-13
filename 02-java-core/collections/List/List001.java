import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class List001 {
    public static void main(String[] args) {
        List<Funcionario> fun = new ArrayList<>();
        Funcionario.adicionar(fun);
        Funcionario.listar(fun);

        fun.stream().map(Funcionario::getNome).collect(Collectors.toList());
    }
}
