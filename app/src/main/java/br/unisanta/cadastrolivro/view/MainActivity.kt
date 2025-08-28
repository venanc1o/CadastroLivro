package br.unisanta.cadastrolivro.view

import br.unisanta.cadastrolivro.R
import br.unisanta.cadastrolivro.model.Livro
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtTitulo = findViewById<EditText>(R.id.edtTitulo)
        val edtAutor = findViewById<EditText>(R.id.edtAutor)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {
            val titulo = edtTitulo.text.toString().trim()
            val autor = edtAutor.text.toString().trim()

            if (titulo.isNotEmpty() && autor.isNotEmpty()) {
                // Cria um objeto da data class Livro
                val livro = Livro(titulo, autor)

                // Cria um Intent para iniciar a próxima tela (DetalhesActivity)
                val intent = Intent(this, DetalhesActivity::class.java)

                // Adiciona o objeto Livro inteiro ao Intent usando a chave "LIVRO_OBJETO"
                intent.putExtra("LIVRO_OBJETO", livro)

                // Inicia a nova tela
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor,  preencha todos os campos.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}