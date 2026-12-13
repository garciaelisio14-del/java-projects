# Java Projects

Exercícios e projetos de estudo em **Java** realizados durante a Licenciatura em Engenharia Informática (Universidade Católica de Angola). O repositório segue uma progressão: fundamentos e POO, API da linguagem, acesso a bases de dados, gráficos 2D, interfaces JavaFX, Spring Boot e segurança.

## Índice

| Módulo | Conteúdo | Tecnologias |
|---|---|---|
| [01-oop-review](01-oop-review/) | Revisão de POO: herança, polimorfismo, interfaces, exceções, coleções, genéricos | Java SE |
| [02-java-core](02-java-core/) | API da linguagem: strings, números, datas, coleções, genéricos, exceções, ficheiros, concorrência, anotações, regex | Java SE |
| [03-jdbc-postgresql](03-jdbc-postgresql/) | Acesso a PostgreSQL com JDBC e padrão DAO | JDBC, PostgreSQL, Maven |
| [04-java-2d](04-java-2d/) | Gráficos 2D, filtros de imagem, editor de formas, impressão | Java 2D, Swing |
| [05-javafx](05-javafx/) | Interfaces gráficas: ~14 projetos Maven e ~40 exemplos de controlos | JavaFX 21, Maven |
| [06-spring-boot](06-spring-boot/) | API REST de cursos, injeção de dependências, arquitetura em camadas | Spring Boot, JPA, MySQL |
| [07-security-servlets](07-security-servlets/) | Cifra AES-GCM, assinatura digital RSA, servlet Jakarta | JCA, Jakarta Servlet |

## Pré-requisitos
- **JDK** (os `pom.xml` indicam a versão alvo de cada módulo; ajusta-a se usares outra)
- **Maven** para os módulos 03, 05 (maven-projects), 06 e 07
- **JavaFX SDK** para executar os exemplos do módulo 05 sem Maven
- **PostgreSQL** (módulo 03) e **MySQL** (módulo 06) para os exemplos com base de dados

## Executar um exercício simples
Os exercícios sem Maven compilam-se a partir da pasta `src` de cada projeto:
```bash
cd 01-oop-review/Aula_2
javac -d out $(find src -name "*.java")
java -cp out aula_2.Main
```

## Credenciais
Nenhuma palavra-passe está no código. Os módulos 03 e 06 lêem-nas de **variáveis de ambiente**:
```bash
export DB_USER=postgres        # módulo 03 (opcional, por defeito: postgres)
export DB_PASSWORD=...         # módulos 03 e 06
export DB_USERNAME=root        # módulo 06 (opcional, por defeito: root)
```
No Windows (PowerShell): `$env:DB_PASSWORD = "..."`.
