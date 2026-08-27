package com.example.tp03_03

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tp03_03.dao.UsuarioDaoImpl
import com.example.tp03_03.model.Usuario

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editPeso = findViewById<EditText>(R.id.edit_peso)
        val editAltura = findViewById<EditText>(R.id.edit_altura)
        val btnCalcular = findViewById<Button>(R.id.btn_calcular)

        btnCalcular.setOnClickListener {
            val pesoTexto = editPeso.text.toString()
            val alturaTexto = editAltura.text.toString()

            if (pesoTexto.isNotEmpty() && alturaTexto.isNotEmpty()) {
                val peso = pesoTexto.toDouble()
                val altura = alturaTexto.toDouble()

                if (altura > 0) {
                    val imc = peso / (altura * altura)
                    val classificacao = obterClassificacao(imc)

                    val usuario = Usuario(peso, altura, imc, classificacao)
                    UsuarioDaoImpl.salvar(usuario)

                    val intent = Intent(this, ResultadoActivity::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Altura deve ser maior que zero", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            }

            editPeso.text.clear()
            editAltura.text.clear()
        }
    }

    private fun obterClassificacao(imc: Double): String {
        return when {
            imc < 18.5 -> "Abaixo do peso"
            imc < 25.0 -> "Peso ideal"
            imc < 30.0 -> "Sobrepeso"
            else -> "Obesidade"
        }
    }
}
