# 01 — Revisão de Programação Orientada a Objetos

Série de aulas de revisão, cada uma com exemplos e um exercício.

| Projeto | Temas |
|---|---|
| `JavaApplication8` (aula 1) | Classes e objetos: `Carro`, `Produto`, `CarrinhoDeCompras`, `ContaBancaria`; exceção personalizada `SaldoInsuficienteException` |
| `Aula_2` | Herança e polimorfismo: `Animal`, `Cachorro`, `Gato`; exercício `Funcionario`, `Gerente`, `Vendedor` |
| `Aula_3` | Classes abstratas e interfaces: `Forma`, `Circulo`, `Quadrado`, `Retangulo`, `Desenhavel`, `Redimensinavel`; exercício com `Pagavel` |
| `Aula_4` | Tratamento de exceções: `InputMismatchException` e exceção própria (`Invalidade`) |
| `Aula_5` | Coleções: `List` (`ArrayList`, `LinkedList`) e `Map` (`HashMap`, `LinkedHashMap`), com a classe `Aluno` |
| `Aula_6` | Genéricos: `Caixa`, `CaixaNumerica`, `Par`, métodos utilitários genéricos; exercício `Pilha` |

## Como executar
```bash
cd Aula_3
javac -d out $(find src -name "*.java")
java -cp out aula_3.Main
```
