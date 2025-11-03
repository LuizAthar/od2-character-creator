package com.luiz.od2.model.atributos

import kotlin.random.Random

// Interface permanece igual
// interface Distribuicao { fun gerarAtributos(): Atributos }

private fun rolar3d6(): Int {
    var s = 0
    repeat(3) { s += Random.nextInt(1, 7) }
    return s
}

private fun rolar4d6DescartarMenor(): Int {
    val d1 = Random.nextInt(1, 7)
    val d2 = Random.nextInt(1, 7)
    val d3 = Random.nextInt(1, 7)
    val d4 = Random.nextInt(1, 7)
    val menor = minOf(d1, d2, d3, d4)
    return d1 + d2 + d3 + d4 - menor
}

// Estilo Clássico: 3d6 em ordem fixa
class DistribuicaoClassica : Distribuicao {
    override fun gerarAtributos(): Atributos {
        val forca = rolar3d6()
        val destreza = rolar3d6()
        val constituicao = rolar3d6()
        val inteligencia = rolar3d6()
        val sabedoria = rolar3d6()
        val carisma = rolar3d6()
        return Atributos(forca, destreza, constituicao, inteligencia, sabedoria, carisma)
    }
}

// Estilo Aventureiro: 3d6 seis vezes e distribui “inteligentemente”
class DistribuicaoAventureira : Distribuicao {
    override fun gerarAtributos(): Atributos {
        val rolls = mutableListOf<Int>()
        repeat(6) { rolls.add(rolar3d6()) }
        // ordenar decrescente sem sortedDescending()
        rolls.sort()      // crescente
        rolls.reverse()   // vira decrescente
        return Atributos(
            rolls[0], // FOR
            rolls[1], // DES
            rolls[2], // CON
            rolls[3], // INT
            rolls[4], // SAB
            rolls[5]  // CAR
        )
    }
}

// Estilo Heróico: 4d6 drop lowest, seis vezes, distribuição “inteligente”
class DistribuicaoHeroica : Distribuicao {
    override fun gerarAtributos(): Atributos {
        val rolls = mutableListOf<Int>()
        repeat(6) { rolls.add(rolar4d6DescartarMenor()) }
        rolls.sort()
        rolls.reverse()
        return Atributos(rolls[0], rolls[1], rolls[2], rolls[3], rolls[4], rolls[5])
    }
}