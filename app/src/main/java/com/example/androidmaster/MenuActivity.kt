package com.example.androidmaster

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidmaster.firstapp.FirstAppActivity
import com.example.androidmaster.imccalculator.ImcActivity
import com.example.androidmaster.todoapp.TodoActivity

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btSaludApp = findViewById<Button>(R.id.btnSaludApp)
        btSaludApp.setOnClickListener{ navigateToSaludApp() }


        val btImcApp = findViewById<Button>(R.id.btnImcApp)
        btImcApp.setOnClickListener{ navigateToImcApp() }

        val btTODO = findViewById<Button>(R.id.btnTODO)
        btTODO.setOnClickListener { navigateToTODOApp() }

    }

    private fun navigateToTODOApp() {
        val intent = Intent(this, TodoActivity::class.java)
        startActivity(intent)

    }

    private fun navigateToImcApp() {
        val intent = Intent(this, ImcActivity::class.java)
        startActivity(intent)
    }
    private fun navigateToSaludApp() {
       val intent = Intent(this, FirstAppActivity::class.java)
        startActivity(intent)
    }
}