# 02 — API da linguagem Java

Exemplos curtos, um por tópico, para consolidar a biblioteca padrão.

| Pasta | Conteúdo |
|---|---|
| [strings](strings/) | Métodos de `String` e `StringBuilder` |
| [numbers](numbers/) | Operações básicas, `Math`, `BigInteger`/`BigDecimal`, conversões, formatação numérica, classes *wrapper* |
| [date-time](date-time/) | Exemplos de data e hora (`DT001`–`DT015`) |
| [collections](collections/) | `Collection`, `List`, `Set`, `Map`, `Queue` e operações agregadas (streams) |
| [generics](generics/) | Classes, interfaces e métodos genéricos; limites e *wildcards* |
| [exceptions](exceptions/) | `try/catch`, exceções verificadas e não verificadas, exceções personalizadas |
| [files-io](files-io/) | Leitura e escrita de ficheiros (`File001`–`File013`), formatação, exceções; inclui um exemplo em Kotlin |
| [concurrency](concurrency/) | Threads e processamento concorrente (`Conc001`–`Conc008`) |
| [annotations](annotations/) | Anotações embutidas (`@Override`, `@Deprecated`, `@SuppressWarnings`…) e anotações próprias (`@Target`, `@Inherited`, `@Repeatable`…) |
| [regex](regex/) | Expressões regulares |
| [teste002-enums](teste002-enums/) | Enumerações (`Opcao`, `Telefone`) |
| [teste001](teste001/) | Classes internas e operações (`Figuras`, `Operacoes`) |
| [platform-environment](platform-environment/) | Exercícios sobre o ambiente da plataforma |
| [exercises](exercises/) | Exercício `Funcionario` |

## Como executar
A maioria dos ficheiros não tem `package`:
```bash
cd collections/List
javac -d out *.java
java -cp out List001
```
Os que declaram `package` (por exemplo em `strings`, `annotations`) executam-se com o nome qualificado, a partir da pasta raiz do tópico:
```bash
cd strings
javac -d out $(find . -name "*.java")
java -cp out <pacote.Classe>
```
Os exemplos que leem ficheiros (`files-io`, `platform-environment`) devem ser executados a partir da sua própria pasta.
