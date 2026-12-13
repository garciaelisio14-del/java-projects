package ao.co.estudos.primeiro_projecto.Exercicios;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
@Service
public class CursoService {

    public String obterCurso(){
        return "Engenharia Informática - Universidade Católica de Angola.";
    }
} **/

@Service
public class CursoService{

    private final CursoRepository repository;
    public CursoService(CursoRepository repository){this.repository = repository;}

    public Curso guardar(Curso curso){ return repository.save(curso); }

    public List<Curso> listar(){
        return repository.findAll();
    }

    public Curso buscarPorId(Long id){
        return repository.findById(id)
                .orElseThrow(()->
                        new CursoNaoEncontradoException("Curso com ID " + id + " não encontrado")

                );
    }

    public Optional<Curso> actualizar(Long id, Curso dados){
        return repository.findById(id).map(curso -> {
            curso.setNome(dados.getNome());
            curso.setDuracao(dados.getDuracao());

            return repository.save(curso);
        });
    }

    public boolean eliminar(Long id){

        if (!repository.existsById(id)){
            return false;
        }

        repository.deleteById(id);
        return true;
    }

   // public void listar(){ repository.listarCursos(); }
}
