package com.luiz.od2.model

import com.luiz.od2.model.atributos.Atributos
import com.luiz.od2.model.atributos.Distribuicao
import com.luiz.od2.model.raca.Raca
import com.luiz.od2.model.classe.Classe

class Personagem(
    val nome: String,
    val raca: Raca,
    val classe: Classe,
    distribuicao: Distribuicao
) {
    val atributos: Atributos = distribuicao.gerarAtributos()

    init {
        // Aplica modificadores raciais assim que o personagem é criado
        raca.aplicarModificacao(atributos)
    }

    // Calcula o valor de ataque total do personagem usando a lógica da classe
    fun calcularAtaque(): Int {
        return classe.calcularAtaque(atributos)
    }

    // Calcula a defesa (CA) do personagem
    fun calcularDefesa(): Int {
        return classe.calcularDefesa(atributos)
    }

    // Exibe os status finais do personagem
    fun exibirStatus() {
        println("Nome: $nome")
        println("Raça: ${raca.descricao()}")
        println("Classe: ${classe.nome} (Nível ${classe.nivel})")
        println("Atributos: $atributos")
        println("Ataque: +${calcularAtaque()}   Defesa (CA): ${calcularDefesa()}")
        println("Habilidade Especial: ${classe.habilidadeEspecial()}")
    }
}