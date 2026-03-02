package OperadoresLogicos

fun main() {

    val nomeProduto = "iMac"
    val preco = 22000.0

    if (nomeProduto == "iMac" && preco >= 10000.0) {

        val desconto = preco * 0.12
        val totalComDesconto = preco - desconto

        println("Desconto de 12% aplicado. Total: R$ $totalComDesconto")
    } else {
        println("Produto sem desconto.")
    }
}
