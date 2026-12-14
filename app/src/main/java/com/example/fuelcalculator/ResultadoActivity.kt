package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Recebe tudo da tela de Distância
        val moeda = intent.getStringExtra("MOEDA") ?: "R$"
        val unidade = intent.getStringExtra("UNIDADE") ?: "km"
        val preco = intent.getDoubleExtra("PRECO", 0.0)
        val consumo = intent.getDoubleExtra("CONSUMO", 0.0)
        val distancia = intent.getDoubleExtra("DISTANCIA", 0.0)
        val litros = intent.getDoubleExtra("LITROS", 0.0)
        val valorTotal = intent.getDoubleExtra("VALOR_TOTAL", 0.0)

        // Coloca os textos na tela
        findViewById<TextView>(R.id.tvValorTotal).text = "%s %.2f".format(moeda, valorTotal)
        findViewById<TextView>(R.id.tvLitros).text = "%.2f litros necessários".format(litros)
        findViewById<TextView>(R.id.tvPreco).text = "%s %.2f/L".format(moeda, preco)
        findViewById<TextView>(R.id.tvConsumo).text = "%.1f %s/L".format(consumo, unidade)
        findViewById<TextView>(R.id.tvDistancia).text = "%.1f %s".format(distancia, unidade)

        // Volta para o Início
        findViewById<Button>(R.id.btnNovoCalculo).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }
    }
}