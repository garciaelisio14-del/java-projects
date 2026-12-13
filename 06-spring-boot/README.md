# 06 — Spring Boot

Projeto `primeiro-projecto`: base de estudo de Spring Boot, com injeção de dependências, API REST e arquitetura em camadas.

## Stack
Spring Boot 4.1.2 · Spring Web MVC · Spring Data JPA · Bean Validation · MySQL · Maven (`java.version` definido no `pom.xml`: ajusta-o ao teu JDK)

## Conteúdo
| Pacote | Descrição |
|---|---|
| `Exercicio_6` | Injeção de dependências: `@Component` (`Computador`, `Processador`) e `@Configuration`/`@Bean` |
| `Exercicio_10` | Componentes `Documento` e `Impressora` |
| `ao.co.estudos.primeiro_projecto.Exercicios` | **API REST de cursos**: entidades `Curso` e `Estudante`, `CursoRepository`, `CursoService`, `CursoController`, tratamento global de erros (`GlobalExceptionHandler`, `CursoNaoEncontradoException`, `ErroResposta`) |
| `arquitecturaEmCamadas` | Camadas Controller → Service → Repository para `Estudante` (a versão anterior, com `/api/estudante`, está comentada no controlador) |

## Endpoints
| Método | URL | Descrição |
|---|---|---|
| GET | `/api/ola`, `/api/sobre` | Rotas de teste |
| POST | `/api/cursos` | Criar curso |
| GET | `/api/cursos` | Listar cursos |
| GET | `/api/cursos/{id}` | Obter curso |
| PUT | `/api/cursos/{id}` | Atualizar curso |
| DELETE | `/api/cursos/{id}` | Remover curso |

Campos de `Curso`: `nome` e `duracao` (inteiro).

> **Nota sobre o *component scan*:** os pacotes `Exercicio_6`, `Exercicio_10` e `arquitecturaEmCamadas` estão fora do pacote da aplicação (`ao.co.estudos.primeiro_projecto`), pelo que o Spring Boot **não os deteta** por defeito. Para os ativar, mover-los para dentro do pacote da aplicação ou usar `@SpringBootApplication(scanBasePackages = {...})`.

## Executar
1. Criar a base de dados (as tabelas são criadas automaticamente pelo JPA com `ddl-auto=update`):
   ```sql
   CREATE DATABASE gestao_cursos;
   ```
2. Definir as credenciais e arrancar (porta **2002**):
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=a_tua_password
   cd primeiro-projecto
   mvn spring-boot:run
   ```
3. Testar:
   ```bash
   curl -X POST http://localhost:2002/api/cursos \
        -H "Content-Type: application/json" \
        -d '{"nome":"Engenharia Informática","duracao":5}'
   curl http://localhost:2002/api/cursos
   ```
