package ao.co.estudos.primeiro_projecto.Exercicios;

import java.time.LocalDateTime;

public class ErroResposta {
    private String mensagem;
    private int status;
    private LocalDateTime datetime;

    public ErroResposta(String mensagem, int status, LocalDateTime datetime){
        this.mensagem = mensagem;
        this.status = status;
        this.datetime = datetime;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getDatetime() {
        return datetime;
    }

    public void setDatetime(LocalDateTime datetime) {
        this.datetime = datetime;
    }
}
