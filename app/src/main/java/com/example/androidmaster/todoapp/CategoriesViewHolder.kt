package com.example.androidmaster.todoapp

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.androidmaster.R

class CategoriesViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    private val tvCategoryName: TextView = view.findViewById(R.id.category_name)
    private val divider : TextView = view.findViewById(R.id.divider)
    fun render(taskCategory: TaskCategory ){

    }
}