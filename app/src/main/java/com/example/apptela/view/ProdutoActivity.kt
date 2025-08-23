package com.example.apptela.view

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apptela.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ProdutoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_produto)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txvNomeProduto = findViewById<TextView>(R.id.txv_nome_produto)
        val txvPrecoProduto = findViewById<TextView>(R.id.txv_preco_produto)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)

        txvNomeProduto.text = intent.getStringExtra("nomeProduto")
        txvPrecoProduto.text = intent.getStringExtra("precoProduto")

        fabVolta.setOnClickListener{
            finish()
        }
    }
}