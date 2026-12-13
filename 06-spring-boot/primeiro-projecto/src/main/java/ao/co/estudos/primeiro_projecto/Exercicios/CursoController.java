package ao.co.estudos.primeiro_projecto.Exercicios;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {
    private final CursoService cursoService;

    public CursoController(CursoService cursoService){ this.cursoService = cursoService; }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Curso guardar(@RequestBody @Valid Curso curso){
        return cursoService.guardar(curso);
    }

    @GetMapping
    public List<Curso> listar(){  return cursoService.listar();}

    @GetMapping("/{id}")
    public ResponseEntity<Curso>buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(cursoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id, @RequestBody @Valid Curso curso){
        return ResponseEntity.of(
                cursoService.actualizar(id, curso)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){

        boolean eliminado = cursoService.eliminar(id);

        if (!eliminado){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
