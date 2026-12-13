import java.io.File

fun main() {
    val file = File("meuarquivo.txt")

    // Escrevendo no arquivo (sobrescrevendo conteúdo existente)
    file.writeText("Olá, Kotlin!\nEste é um arquivo criado com File.")

    // Adicionando mais texto sem apagar o que já existe
    file.appendText("\nNova linha adicionada!")

    println("Arquivo criado com sucesso: ${file.absolutePath}")
}
