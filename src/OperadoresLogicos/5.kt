package OperadoresLogicos
    fun main() {

        println("voce e motorista ? (sim/nao):")
        val verificacao = readLine()?.trim()?.equals("sim", ignoreCase = true) == true

        println("qual sua idade ?")
        val idade = readLine()?.toIntOrNull()


        if (verificacao === null) {
            println("resposta invalida")

        }

        if (idade === null) {
            println("resposta invalida")
        } else if (verificacao && idade >= 30) {
            println("Voce pode dirigir")

        } else {
            println("Voce não pode dirigir")
        }


    }
