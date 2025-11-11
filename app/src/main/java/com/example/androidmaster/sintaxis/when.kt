package com.example.androidmaster.sintaxis

fun main() {
    getMonth(1)
}

fun getMonth(month:Int){
    // When es una estructura de control similar a switch en otros lenguajes
    when(month){
        1 -> println("Enero")
        2 -> println("Febrero")
        3 -> println("Marzo")
        4 -> println("Abril")
        5 -> println("Mayo")
        6 -> println("Junio")
        7 -> println("Julio")
        8 -> println("Agosto")
        9 -> println("Septiembre")
        10 -> println("Octubre")
        11 -> println("Noviembre")
        12 -> println("Diciembre")
        else -> println("Mes no válido")
    }
}

// opcion 1
fun getMonth2(month:Int){
    // When también puede ser utilizado para evaluar rangos
    when(month){
        in 1..3 -> println("Primer trimestre")
        in 4..6 -> println("Segundo trimestre")
        in 7..9 -> println("Tercer trimestre")
        in 10..12 -> println("Cuarto trimestre")
        else -> println("Mes no válido")
    }
}

// otra forma de else en el when
 fun getMonth6(month:Int){
    // When también puede ser utilizado para evaluar rangos
    when(month){
        in 1..3 -> println("Primer trimestre")
        in 4..6 -> println("Segundo trimestre")
        in 7..9 -> println("Tercer trimestre")
        in 10..12 -> println("Cuarto trimestre")
        !in 1..12 -> {
            println("Mes no válido")
        }
    }

// opcion 2
fun getMonth3(month:Int){
    // When también puede ser utilizado para evaluar rangos
    when(month){
        1,2,3 -> println("Primer trimestre")
        4,5,6 -> println("Segundo trimestre")
        7,8,9 -> println("Tercer trimestre")
        10,11,12 -> println("Cuarto trimestre")
        else -> println("Mes no válido")
    }
}

// opcion 3 retorno en vez de un print en cada caso
fun getMonth4(month:Int):String{
    // When también puede ser utilizado para evaluar rangos
    return when(month){
        1,2,3 -> "Primer trimestre"
        4,5,6 -> "Segundo trimestre"
        7,8,9 -> "Tercer trimestre"
        10,11,12 -> "Cuarto trimestre"
        else -> "Mes no válido"
    }
}

// opcion 4 retorno en vez de un valor sean varios valores caso
fun getMonth5(month:Int):String {
    // When también puede ser utilizado para evaluar rangos
    return when (month) {
        1, 2, 3 -> "Primer trimestre"
        4, 5, 6 -> "Segundo trimestre"
        7, 8, 9 -> "Tercer trimestre"
        10, 11, 12 -> "Cuarto trimestre"
        else -> {
            println("Mes no válido")
            "lastima"
        }
    }
}
    // opcion 5 retorno en vez de un valor sean varios valores caso
    fun getMonth6(month:Int):String =  when (month) {
            1, 2, 3 -> "Primer trimestre"
            4, 5, 6 -> "Segundo trimestre"
            7, 8, 9 -> "Tercer trimestre"
            10, 11, 12 -> "Cuarto trimestre"
            else -> {
                println("Mes no válido")
                "lastima"
            }
        }

    // When también puede ser utilizado para evaluar tipos de datos en una variable
    fun result(value: Any) {
        when (value) {
            is Int -> value + value
            is String -> println(value)
            is Boolean -> if(value) println("Es verdadero") else println("Es falso")
            else -> println("No se reconoce el tipo")
        }
    }
 }




