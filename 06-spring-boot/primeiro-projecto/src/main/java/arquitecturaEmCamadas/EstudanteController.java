package arquitecturaEmCamadas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
@RestController
@RequestMapping("/api/estudante")
public class EstudanteController {

    @GetMapping
    public String listar(){
        return "Lista de estudante";
    }
} **/

@RestController
@RequestMapping
public class EstudanteController {
    private  final EstudanteService estudanteService;

    public EstudanteController(EstudanteService estudanteService){this.estudanteService = estudanteService; }

    @GetMapping
    public String listar(){ return estudanteService.listarEstudantes(); }
}
