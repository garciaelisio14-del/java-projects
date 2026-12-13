# 03 — JDBC com PostgreSQL

Acesso a uma base de dados PostgreSQL (`books`, tabela `authors`) com JDBC.

| Projeto | Descrição |
|---|---|
| `JBDC001` | Primeira ligação: lista os autores ordenados por apelido (`ListarAutores`) |
| `JDBC002` | Padrão **DAO**: `Autor`, interface `AutorDAO`, implementação `AutorDAOPostgres` e classe `Conexao` |

## Preparar a base de dados
```bash
createdb books
psql -d books -f sql/schema.sql
```

## Executar
```bash
export DB_PASSWORD=a_tua_password      # e opcionalmente DB_USER
cd JDBC002
mvn compile exec:java -Dexec.mainClass=com.mycompany.jdbc002.JDBC002
```
A palavra-passe é lida da variável de ambiente `DB_PASSWORD` (não está no código).

## Competências demonstradas
`DriverManager`, `PreparedStatement`, `ResultSet`, separação entre acesso a dados (DAO) e modelo.
