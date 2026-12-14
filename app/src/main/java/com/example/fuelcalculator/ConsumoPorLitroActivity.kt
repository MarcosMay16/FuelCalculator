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

class ConsumoPorLitroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_consumo_por_litro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Recebe tudo da tela anterior
        val moeda = intent.getStringExtra("MOEDA") ?: "R$"
        val unidade = intent.getStringExtra("UNIDADE") ?: "km"
        val preco = intent.getDoubleExtra("PRECO", 0.0)

        val tilConsumo = findViewById<TextInputLayout>(R.id.tilConsumo)
        val edtConsumoPorLitro = findViewById<EditText>(R.id.edtConsumoPorLitro)
        val btnProximo = findViewById<Button>(R.id.btnConsumoLitroProximo)

        // Mostra km/L ou mi/L do lado do campo
        tilConsumo.suffixText = "$unidade/L"

        btnProximo.setOnClickListener {
            val consumo = edtConsumoPorLitro.text.toString().replace(",", ".").toDoubleOrNull()

            if (consumo == null || consumo == 0.0) {
                edtConsumoPorLitro.error = "Digite o consumo do carro"
            } else {
                val intent = Intent(this, DistanciaActivity::class.java)
                intent.putExtra("MOEDA", moeda)
                intent.putExtra("UNIDADE", unidade)
                intent.putExtra("PRECO", preco)
                intent.putExtra("CONSUMO", consumo)
                startActivity(intent)
            }
        }
    }
}