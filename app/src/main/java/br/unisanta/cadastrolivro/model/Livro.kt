package br.unisanta.cadastrolivro.model

import java.io.Serializable

data class Livro(
    val titulo: String,
    val autor: String
) : Serializable