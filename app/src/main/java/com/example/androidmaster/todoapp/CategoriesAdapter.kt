package com.example.androidmaster.todoapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.androidmaster.R

// esta clase se encarga de adaptar los datos de la lista de categorías a la vista del RecyclerView
class CategoriesAdapter(private val categories:List<TaskCategory>): RecyclerView.Adapter<CategoriesViewHolder>()  {

    // se encarga de crear las vistas de los elementos del RecyclerView
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoriesViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task_category, parent, false)
        return CategoriesViewHolder(view)
    }

    // se encarga de enlazar los datos de la lista de categorías con las vistas del RecyclerView
    override fun onBindViewHolder(
        holder: CategoriesViewHolder,
        position: Int
    ) {
        holder.render(categories[position])
    }

    // se encarga de devolver el número de elementos de la lista de categorías
    override fun getItemCount() = categories.size


}