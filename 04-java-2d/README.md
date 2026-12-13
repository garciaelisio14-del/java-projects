# 04 — Java 2D

Gráficos 2D com `Graphics2D` e Swing.

| Pasta | Conteúdo |
|---|---|
| `Intr_API_2D/M_M` | Introdução à API: formas e preenchimentos com gradiente (`Geom`, `Geom001`–`Geom004`) e impressão (`HelloWorldPrinter`, `PrintDialogExample`, `PaginationExample`, `PrintUIWindow`) |
| `Java_2D` | Demonstrações: estrela rotativa (`DemoEstrelaRotativa`), gradiente e textura (`DemoGradienteTextura`), painéis de arte e formas |
| `Java_2D/Processamento_2D` | Filtros de imagem: desfocar (`BlurFilter`), inverter cores (`InvertFilter`) e `Java2DImageFilter`; imagem de exemplo `ccnproute.png` |
| `Java_2D_GUI/App` | Mini-editor de formas: `MyShape`, `MyLine`, `MyOval`, `MyRectangle`, `MyShapeController`, `PainelDesenho` |

## Como executar
```bash
cd Java_2D/Processamento_2D/src
javac *.java
java Main          # executar a partir desta pasta: lê ccnproute.png
```
Em `Processamento_2D`, o programa lê `ccnproute.png` do diretório atual e grava a imagem processada.
