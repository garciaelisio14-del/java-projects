package ao.co.estudos.primeiro_projecto.Exercicios;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.reflect.Field;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CursoNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> tratarCursoNaoEncontrado(CursoNaoEncontradoException ex){

        ErroResposta erro = new ErroResposta(ex.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                LocalDateTime.now()
                );
        ResponseEntity<ao.co.estudos.primeiro_projecto.Exercicios.ErroResposta> body = ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
        return body;

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> tratarErrosValidacao(MethodArgumentNotValidException ex){
        StringBuilder mensagem = new StringBuilder();

        for (FieldError error : ex.getBindingResult().getFieldErrors()){
            mensagem.append(error.getField()).append(": ").append(error.getDefaultMessage()).append("; ");
        }
        ErroResposta resposta = new ErroResposta(mensagem.toString(), HttpStatus.BAD_REQUEST.value(),
                LocalDateTime.now());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(resposta);
    }
}
