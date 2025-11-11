package com.example.androidmaster.sintaxis

fun main() {
    ifBasico()
}
fun ifBasico() {
    val numero = 10
    if (numero > 5) {
        println("El número es mayor a 5")
    }

    if (numero < 5) {
        println("El número es menor a 5")
    } else {
        println("El número es mayor o igual a 5")
    }

    if (numero == 5) {
        println("El número es igual a 5")
    } else if (numero == 10) {
        println("El número es igual a 10")
    } else {
        println("El número no es ni 5 ni 10")
    }

    val resultado = if (numero > 5) {
        "El número es mayor a 5"
    } else {
        "El número es menor o igual a 5"
    }

    println(resultado)

    val resultado2 = if (numero > 5) "El número es mayor a 5" else "El número es menor o igual a 5"

    println(resultado2)

    // Operador and
    if (numero > 5 && numero < 15) {
        println("El número es mayor a 5 y menor a 15")
    }

    // Operador or
    if (numero < 5 || numero > 15) {
        println("El número es menor a 5 o mayor a 15")
    }

    // Operador not
    if (!(numero > 5)) {
        println("El número no es mayor a 5")
    }

}