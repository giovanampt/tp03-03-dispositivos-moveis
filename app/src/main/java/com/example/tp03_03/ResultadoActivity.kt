package com.example.tp03_03

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.tp03_03.dao.UsuarioDaoImpl
import java.util.Locale

class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val txtImc = findViewById<TextView>(R.id.txt_imc)
        val txtClassificacao = findViewById<TextView>(R.id.txt_classificacao)
        val btnVoltar = findViewById<Button>(R.id.btn_voltar)

        val usuario = UsuarioDaoImpl.obter()

        if (usuario != null) {
            txtImc.text = String.format(Locale.getDefault(), "IMC: %.2f", usuario.imc)
            txtClassificacao.text = usuario.classificacao
        }

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}
