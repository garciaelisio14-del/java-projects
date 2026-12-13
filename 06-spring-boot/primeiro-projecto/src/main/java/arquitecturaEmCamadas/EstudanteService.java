package arquitecturaEmCamadas;

import org.springframework.stereotype.Service;

/**
@Service
public class EstudanteService {

    public String listarEstudante(){return "Elisio, Augusto e Garcia"; }

} **/

@Service
public class EstudanteService{
    private EstudanteRepository repository;

    public EstudanteService(EstudanteRepository repository){this.repository = repository;}
    public String listarEstudantes(){return repository.consultar();}
}
