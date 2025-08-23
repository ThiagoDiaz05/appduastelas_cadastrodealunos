package com.example.apptela.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apptela.R
import com.example.apptela.model.Produto
import com.google.android.material.floatingactionbutton.FloatingActionButton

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
        val edtNomeProduto = findViewById<EditText>(R.id.edt_nome_produto)
        val edtPrecoProduto = findViewById<EditText>(R.id.edt_preco_produto)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)
        var produto = Produto ("sem Produto",0.0)

        btnCadastrar.setOnClickListener{
            val nome = edtNomeProduto.text.toString()
            val preco = edtPrecoProduto.text.toString().toDouble()
            produto = Produto(nome,preco)
            alertaSucesso()
            edtNomeProduto.text.clear()
            edtPrecoProduto.text.clear()
        }

        fabAvanca.setOnClickListener{
            val intent = Intent (this, ProdutoActivity::class.java)
            intent.putExtra("nomeProduto", produto.nomeProduto)
            intent.putExtra("precoProduto" , produto.precoProduto.toString())
            startActivity(intent)
        }
    }
    fun alertaSucesso(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Sucesso")
        builder.setTitle("Cadastro Ok!")
        val alert = builder.create()
        alert.show()

    }
}