package com.luiz.od2.model.classe

import com.luiz.od2.model.atributos.Atributos


abstract class Classe(val nome: String, var nivel: Int = 1) {
    // Calcula o valor de ataque base da classe no nível atual (pode usar atributos para modificador)
    abstract fun calcularAtaque(atributos: Atributos): Int

    // Calcula a defesa (Classe de Armadura, CA) do personagem, considerando destreza
    open fun calcularDefesa(atributos: Atributos): Int {
        val modDestreza = calcularModificador(atributos.destreza)
        return 10 + modDestreza  // CA base 10 + mod destreza
    }

    // Descrição ou uso da habilidade especial da classe
    abstract fun habilidadeEspecial(): String

    // Método auxiliar para calcular modificador de atributo (baseado na tabela OD2)
    protected fun calcularModificador(valor: Int): Int {
        return when (valor) {
            in 2..3 -> -3
            in 4..5 -> -2
            in 6..8 -> -1
            in 9..12 -> 0
            in 13..14 -> 1
            in 15..16 -> 2
            in 17..18 -> 3
            else -> (valor - 10) / 2  // extensão simples para valores acima de 18, se ocorrerem
        }
    }
}