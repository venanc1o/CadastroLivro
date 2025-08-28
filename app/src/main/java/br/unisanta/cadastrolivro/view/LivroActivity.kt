package br.unisanta.cadastrolivro.view

import br.unisanta.cadastrolivro.R
import br.unisanta.cadastrolivro.model.Livro
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalhesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_livro)

        val txtTituloDetalhe = findViewById<TextView>(R.id.txtTituloDetalhe)
        val txtAutorDetalhe = findViewById<TextView>(R.id.txtAutorDetalhe)

        // Recebe o Intent que iniciou esta tela
        val intent = intent

        // Extrai o objeto Livro do Intent e faz a conversão de tipo (casting)
        val livro = intent.getSerializableExtra("LIVRO_OBJETO") as? Livro

        // Verifica se o objeto foi recebido corretamente
        if (livro != null) {
            // Exibe os dados do objeto Livro nos TextViews
            txtTituloDetalhe.text = "Título: ${livro.titulo}"
            txtAutorDetalhe.text = "Autor: ${livro.autor}"
        } else {
            // Caso não receba o objeto, exibe uma mensagem de erro
            txtTituloDetalhe.text = "Erro: Dados do livro não encontrados."
            txtAutorDetalhe.text = ""
        }
    }
}