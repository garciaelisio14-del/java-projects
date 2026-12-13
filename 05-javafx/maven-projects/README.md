# Projetos Maven (JavaFX + FXML)

Cada pasta é um projeto independente com `pom.xml`, vista FXML e controlador.

| Projeto | Tema |
|---|---|
| `HelloFx`, `HelloFx001`, `HelloFx002` | Primeiros projetos, FXML e controladores |
| `Welcome` | Ecrã de boas-vindas |
| `Logout` | Confirmação de saída |
| `TrocarCor` | Alteração de cores |
| `CaixadeEscolha` | Caixas de escolha |
| `Listas` | Listas |
| `Data` | Seleção de datas |
| `Spinner` | Controlo *spinner* |
| `Progresso` | Barra de progresso |
| `Termometro` | Termómetro |
| `FlowPane` | Layout `FlowPane` |
| `Imagens` | Imagens |

## Como executar
```bash
cd HelloFx
mvn clean javafx:run
```
Os `pom.xml` definem o nível da linguagem (`source`/`target`). **Ajusta-o à versão do JDK que tens instalada** antes de compilar.
