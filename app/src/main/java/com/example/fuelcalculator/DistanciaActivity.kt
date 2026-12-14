package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputLayout

class DistanciaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distancia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Recebe tudo da tela anterior
        val moeda = intent.getStringExtra("MOEDA") ?: "R$"
        val unidade = intent.getStringExtra("UNIDADE") ?: "km"
        val preco = intent.getDoubleExtra("PRECO", 0.0)
        val consumo = intent.getDoubleExtra("CONSUMO", 0.0)

        val tilDistancia = findViewById<TextInputLayout>(R.id.tilDistancia)
        val edtDistancia = findViewById<EditText>(R.id.edtDistancia)
        val btnCalcular = findViewById<Button>(R.id.btnDistanciaCalcular)

        // Mostra km ou mi do lado do campo
        tilDistancia.suffixText = unidade

        btnCalcular.setOnClickListener {
            val distancia = edtDistancia.text.toString().replace(",", ".").toDoubleOrNull()

            if (distancia == null) {
                edtDistancia.error = "Digite a distância"
            } else {
                // A conta é a mesma para km ou milhas
                val litros = distancia / consumo
                val valorTotal = litros * preco

                val intent = Intent(this, ResultadoActivity::class.java)
                intent.putExtra("MOEDA", moeda)
                intent.putExtra("UNIDADE", unidade)
                intent.putExtra("PRECO", preco)
                intent.putExtra("CONSUMO", consumo)
                intent.putExtra("DISTANCIA", distancia)
                intent.putExtra("LITROS", litros)
                intent.putExtra("VALOR_TOTAL", valorTotal)
                startActivity(intent)
            }
        }
    }
}