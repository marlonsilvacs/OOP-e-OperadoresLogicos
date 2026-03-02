package OperadoresLogicos

fun main() {

    print("Você é motorista? (sim/nao): ")
    val ehMotorista = readLine()
        ?.trim()
        ?.equals("sim", ignoreCase = true) == true

    print("Informe sua idade: ")
    val idade = readLine()?.toIntOrNull()

    if (idade == null) {
        println("Idade invalida.")
    } else if (ehMotorista || idade >= 17) {
        println("Voce pode dirigir ")
    } else {
        println("Voce nao pode dirigir ")
    }
}
