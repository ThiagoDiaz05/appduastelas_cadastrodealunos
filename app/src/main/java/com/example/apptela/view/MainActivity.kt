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
import com.example.apptela.model.Aluno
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
        val edtNomeAluno = findViewById<EditText>(R.id.edt_nome_aluno)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)
        var aluno = Aluno ("sem Produto",0)

        btnCadastrar.setOnClickListener{
            val nome = edtNomeAluno.text.toString()
            val numero = (1000..9999).random()
            aluno = Aluno(nome,numero)
            alertaSucesso()
            edtNomeAluno.text.clear()
        }

        fabAvanca.setOnClickListener{
            val intent = Intent (this, AlunoActivity::class.java)
            intent.putExtra("nomeAluno", aluno.nomeAluno)
            intent.putExtra("matriculaAluno" , aluno.matriculaAluno.toString())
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