package ao.co.estudos.primeiro_projecto.Exercicios;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CursoRepository1 {

    private final ArrayList<String> curso = new java.util.ArrayList<>(List.of(
            "Engenharia Informática", "Engenharia de Telecomunicacoes", "Engenharia de Redes"
    ));

    public List<String> listarCursos(){
        return curso;
    }

    public void adicionarCurso(String nome){ curso.add(nome);}
}
