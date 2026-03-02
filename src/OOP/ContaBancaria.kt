package OOP

class ContaBancaria {
    var saldo: Double = 0.0
        private set

    lateinit var titular: String

    fun depositar(valor: Double) {
        if (valor > 0) {
            saldo += valor
            println("Deposito de R$$valor realizado com sucesso!")
        } else {
            println("Valor de deposito deve ser positivo!")
        }
    }

    fun sacar(valor: Double) {
        if (valor > 0) {
            if (valor <= saldo) {
                saldo -= valor
                println(" Saque de R$$valor realizado com sucesso!")
            } else {
                println(" Saldo insuficiente! Seu saldo atual e R$$saldo")
            }
        } else {
            println(" Valor de saque deve ser positivo!")
        }
    }

    fun buscarSaldo(): Double {
        return saldo
    }

    fun exibirSaldo() {
        println("\n O saldo de $titular e de R$$saldo")
    }
}

fun main() {
    val conta = ContaBancaria()

    println(" BANCO UNIFAN \n")

    // Definir titular
    print("Digite o nome do titular da conta: ")
    conta.titular = readln()

    var opcao: Int

    do {
        println("\n--- MENU ---")
        println("1 - Depositar")
        println("2 - Sacar")
        println("3 - Ver saldo")
        println("0 - Sair")
        print("Escolha uma opcao: ")

        opcao = readln().toIntOrNull() ?: -1

        when (opcao) {
            1 -> {
                print("Digite o valor para depositar: R$")
                val valor = readln().toDoubleOrNull() ?: 0.0
                conta.depositar(valor)
            }
            2 -> {
                print("Digite o valor para sacar: R$")
                val valor = readln().toDoubleOrNull() ?: 0.0
                conta.sacar(valor)
            }
            3 -> {
                conta.exibirSaldo()
            }
            0 -> println("\n Obrigado por usar o Banco Unifan!")
            else -> println(" Opcaoo invalida!")
        }
    } while (opcao != 0)
}