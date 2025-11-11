package com.example.androidmaster.todoapp

// sealed significa que no se puede extender esta clase
// y se usa para crear una jerarquía de clases selladas que representan un conjunto cerrado
sealed class TaskCategory {
    object Personal: TaskCategory();
    object Bussiness: TaskCategory();
    object Other: TaskCategory();
}

