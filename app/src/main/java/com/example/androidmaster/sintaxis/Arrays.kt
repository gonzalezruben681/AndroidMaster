package com.example.androidmaster.sintaxis

fun main(){
    //Indice 0 - 6
    // Tamaño fijo de 7
    val weekDays = arrayOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")

    // Acceder a un elemento del array
    println( weekDays[0])
    // size sirve para saber cuantos elementos tiene el array
    println( weekDays.size)

    // Modificar un elemento del array
    weekDays[0] = "Lunes"
    println( weekDays[0])

    if(weekDays.size > 8){
        println("El array tiene más de 8 elementos")
    } else {
        println("El array tiene menos de 8 elementos")
    }

    for (i in weekDays.indices){
        println(weekDays[i])
    }

    for (i in 0 until weekDays.size){
        println(weekDays[i])
    }

    // Iterar un array
    for (day in weekDays){
        println(day)
    }

    // Iterar un array con índice
    for ((index, day) in weekDays.withIndex()){
        println("El día $day está en la posición $index")
    }

    
}