package com.example.androidmaster.sintaxis

fun main() {
    list()
    mutableList()
}

fun list() {
    var readOnly: List<String> = listOf("a", "b", "c") // Lista de solo lectura inmutable
    println(readOnly[0]) // a
    println(readOnly.get(0)) // a
    println(readOnly.size) // 3
    println(readOnly.last()) // c
    println(readOnly.contains("a")) // true
    println(readOnly.indexOf("b")) // 1
    println(readOnly.isEmpty()) // false
    println(readOnly.isNotEmpty()) // true
    println(readOnly.subList(0, 2)) // [a, b]- sirve para obtener una sublista

    // filtrar
    println(readOnly.filter { it == "a" }) // [a]
    println(readOnly.filter { it.contains("a")})
    // iterar
    readOnly.forEach { println(it) }
    readOnly.forEach { letra -> println(letra) }
    // iterar con índice
    readOnly.forEachIndexed { index, value -> println("El valor $value está en la posición $index") }
}

fun mutableList() {
    val mutableList: MutableList<String> = mutableListOf("a", "b", "c") // Lista mutable
    mutableList.add("d") // Agregar un elemento al final
    println(mutableList)
    mutableList.add(0, "z") // Agregar un elemento en una posición específica
    mutableList.removeAt(0)
    mutableList[0] = "e"
    println(mutableList)

    if(mutableList.isEmpty()){
        println("La lista tiene más de 3 elementos")
    } else {
       mutableList.forEach { println(it) }
    }
}