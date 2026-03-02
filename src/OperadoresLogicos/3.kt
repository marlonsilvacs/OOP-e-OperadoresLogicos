package OperadoresLogicos

fun main (){

    println("Digite sua idade")
    val idade = readLine()?.toIntOrNull()

    if (idade === null ){
        println("idade invalida")
    };
    else if (idade <= 18){
        println("Voce tem $idade, entao nao pode dirigir")
    };
    else{
        println("Voce tem $idade anos e pode dirigir")
    };

}