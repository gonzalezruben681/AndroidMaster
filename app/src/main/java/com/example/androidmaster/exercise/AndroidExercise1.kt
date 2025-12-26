 package com.example.androidmaster.exercise

fun main() {
    val morningNotification = 51
    val eveningNotification = 135

    printNotificationSummary(morningNotification)
    printNotificationSummary(eveningNotification)
}

fun printNotificationSummary(numberOfMessages: Int) {
   if(numberOfMessages >=100) {
       println("Tienes más de 100 mensajes")
   } else {
       println("Tienes de $numberOfMessages mensajes")
   }
}

