package com.luiz.od2.controller

import com.luiz.od2.model.Personagem
import com.luiz.od2.model.atributos.*
import com.luiz.od2.model.classe.*
import com.luiz.od2.model.raca.*

class CharacterController {

    fun criarDistribuicao(tipo: DistribuicaoTipo): Distribuicao =
        when (tipo) {
            DistribuicaoTipo.CLASSICO -> DistribuicaoClassica()
            DistribuicaoTipo.AVENTUREIRO -> DistribuicaoAventureira()
            DistribuicaoTipo.HEROICO -> DistribuicaoHeroica()
        }

    fun criarRaca(nome: String): Raca = when (nome) {
        "Humano" -> Humano()
        "Elfo" -> Elfo()
        "Anão" -> Anao()
        "Orc" -> Orc()
        else -> Humano()
    }

    fun criarClasse(nome: String, nivel: Int): Classe = when (nome) {
        "Guerreiro" -> Guerreiro(nivel)
        "Ladrão" -> Ladrao(nivel)
        "Mago" -> Mago(nivel)
        else -> Guerreiro(nivel)
    }

    fun gerarPersonagem(
        nome: String,
        racaNome: String,
        classeNome: String,
        nivel: Int,
        dist: DistribuicaoTipo
    ): Personagem {
        val raca = criarRaca(racaNome)
        val classe = criarClasse(classeNome, nivel)
        val distribuicao = criarDistribuicao(dist)
        return Personagem(nome, raca, classe, distribuicao)
    }
}
