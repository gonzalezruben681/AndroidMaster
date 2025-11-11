package com.example.androidmaster.sintaxis

fun main (){
    var name: String? = null
    println(name?.get(0) ?: "No hay nombre")
}