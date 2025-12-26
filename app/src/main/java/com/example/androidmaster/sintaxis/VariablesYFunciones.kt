package com.example.androidmaster.sintaxis

/**
 *
 * This is a class to demonstrate the use of variables in Kotlin
 */
val a = 10
fun main(){


    /**
     * Variables de alfanméricas en Kotlin
     */

    // Char
    val char:Char = 'A'
    val char2:Char = '1'
    val char3:Char = '@'

    // String
    val string:String = "Hello World"
    val string2 = "Hello World 2"

    /**
     * Variables booleanas en Kotlin
     */

    // Boolean
    //val quiere decir value y es una variable constante que no se puede cambiar
    val isTrue:Boolean = true
    val isFalse:Boolean = false

    // variables de tipo var se pueden cambiar en cualquier momento
    var name2 = "John Doe"
    var age2 = 30
    age2 = 31 // este valor se puede cambiar

    variablesNumericas()

println("Char: $char, Char2: $char2, Char3: $char3, String: $string, isTrue: $isTrue, isFalse: $isFalse")

    /**
     * operaciones aritméticas
     */

    val b = 20

    val sum = a + b
    val sub = a - b
    val mul = a * b
    val div = a / b

    println("Sum: $sum, Sub: $sub, Mul: $mul, Div: $div")

    showMyName()
    showMyName2(30)
    println( restar(10, 5) )
    println( suma(10) )
}

// funciones en Kotlin

fun variablesNumericas() {
    /**
    Variables numericas en Kotlin
     **/
    // val es una palabra reservada para declarar una variable constante

    val name = "John Doe" // This is a constant variable

    // Int -2,147,483,648 to 2,147,483,647
    val age: Int = 30

    // Long -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
    val longNumber: Long = 1000000000000000000

    // Float 32-bit floating point number
    val floatNumber: Float = 3.14f

    // Double 64-bit floating point number
    val doubleNumber: Double = 3.14

    println("Name: $name, Age: $age, Long Number: $longNumber, Float Number: $floatNumber, Double Number: $doubleNumber")
}

fun variablesNumericas2() {
    /**
    Variables numericas en Kotlin
     **/
    // val es una palabra reservada para declarar una variable constante

    val name = "John Doe" // This is a constant variable

    // Int -2,147,483,648 to 2,147,483,647
    val age: Int = 30

    // Long -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
    val longNumber: Long = 1000000000000000000

    // Float 32-bit floating point number
    val floatNumber: Float = 3.14f

    // Double 64-bit floating point number
    val doubleNumber: Double = 3.14

    println("Name: $name, Age: $age, Long Number: $longNumber, Float Number: $floatNumber, Double Number: $doubleNumber")
}

fun showMyName(){
    println("John Doe")
}

fun showMyName2(currentAage: Int){
    println("John Doe, Age: $currentAage")
}

fun restar(a: Int, b: Int): Int { // Int es el tipo de dato que va a retornar la función
    return a - b
}

fun suma(a: Int, b: Int = 20 ): Int { // parametro por defecto y retorno de la función
    return a + b
}

fun restar2(a: Int, b: Int): Int = a - b // esta es otra forma de escribir la función anterior
