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

class PrecoCombustivelActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_preco_combustivel)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Recebe as escolhas da tela de Início
        val moeda = intent.getStringExtra("MOEDA") ?: "R$"
        val unidade = intent.getStringExtra("UNIDADE") ?: "km"

        val tilPreco = findViewById<TextInputLayout>(R.id.tilPreco)
        val edtPrecoCombustivel = findViewById<EditText>(R.id.edtPrecoCombustivel)
        val btnProximo = findViewById<Button>(R.id.btnPrecoCombustivelCalcular)

        // Mostra a moeda escolhida do lado do campo (ex.: €/L)
        tilPreco.suffixText = "$moeda/L"

        btnProximo.setOnClickListener {
            val preco = edtPrecoCombustivel.text.toString().replace(",", ".").toDoubleOrNull()

            if (preco == null) {
                edtPrecoCombustivel.error = "Digite o preço do combustível"
            } else {
                val intent = Intent(this, ConsumoPorLitroActivity::class.java)
                intent.putExtra("MOEDA", moeda)
                intent.putExtra("UNIDADE", unidade)
                intent.putExtra("PRECO", preco)
                startActivity(intent)
            }
        }
    }
}