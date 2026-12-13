# Exemplos de controlos JavaFX

Cada pasta tem uma classe `Application` autónoma sobre um controlo ou tipo de gráfico.

| Categoria | Pastas |
|---|---|
| Controlos básicos | `Botoes`, `CheckBox`, `RadioButton`, `Toggle-button`, `Choice`, `Caixa_combinada_16`, `Campo_de_Texto`, `Campo_Senha`, `Label001`, `Links`, `Slider_01`, `Separator_`, `Dica_Ferramenta` |
| Painéis e navegação | `Painel_Rolagem`, `Painel_Titulo`, `Barra_Rolagem`, `Controle_Paginacao`, `Classe_Menu`, `Barras_Progressos` |
| Seletores | `ColorPicker`, `Seleçao_Cores`, `Selector_Arquivos`, `Selector_Date` |
| Listas, tabelas e árvores | `Visualizacao_Lista`, `Visualizacao_Tabela`, `TableViewDemo`, `TreeTableView`, `Vista_Em_Arvore`, `Visual_Em_Arvore` |
| Gráficos | `Grafico_Area`, `Grafico_Barra`, `Grafico_Bolhas`, `Grafico_Dispersao`, `Grafico_Linhas`, `Grafico_Pizza` |
| Texto e HTML | `Editor_HTML`, `HTMLEDITOr`, `Trabal_Text` |

## Como executar (sem Maven)
Com o [JavaFX SDK](https://openjfx.io/) descarregado:
```bash
cd Botoes
javac --module-path /caminho/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml,javafx.web -d out $(find src -name "*.java")
java  --module-path /caminho/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml,javafx.web -cp out <pacote.ClassePrincipal>
```
