package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButtonToggleGroup

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toggleMoeda = findViewById<MaterialButtonToggleGroup>(R.id.toggleMoeda)
        val toggleUnidade = findViewById<MaterialButtonToggleGroup>(R.id.toggleUnidade)
        val btnComecar = findViewById<Button>(R.id.btnComecar)

        btnComecar.setOnClickListener {
            // Descobre qual moeda está marcada
            val moeda = when (toggleMoeda.checkedButtonId) {
                R.id.btnEuro -> "€"
                R.id.btnDolar -> "US$"
                else -> "R$"
            }
            // Descobre qual unidade está marcada
            val unidade = if (toggleUnidade.checkedButtonId == R.id.btnMilhas) "mi" else "km"

            val intent = Intent(this, PrecoCombustivelActivity::class.java)
            intent.putExtra("MOEDA", moeda)
            intent.putExtra("UNIDADE", unidade)
            startActivity(intent)
        }
    }
}