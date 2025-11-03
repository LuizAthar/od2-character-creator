package com.luiz.od2.model.classe

import com.luiz.od2.model.atributos.Atributos

class Guerreiro(nivel: Int = 1) : Classe(nome = "Guerreiro", nivel = nivel) {
    override fun calcularAtaque(atributos: Atributos): Int {
        // Base de Ataque: Guerreiro ganha +1 por nível (nível 1 -> BA 1, nível 2 -> BA 2, etc.):contentReference[oaicite:44]{index=44}
        // Modificador de Força influencia ataque corpo a corpo.
        val baseAtaque = nivel  // suposição: BA = nível (válido para nivel 1=1, nivel 2=2, etc.)
        val modForca = calcularModificador(atributos.forca)
        return baseAtaque + modForca
    }

    override fun habilidadeEspecial(): String {
        // Exemplo: descrever a habilidade "Aparar" do guerreiro (nível 1)
        return "Aparar – Pode sacrificar escudo ou arma para absorver completamente o dano de um ataque recebido:contentReference[oaicite:45]{index=45}."
    }
}

class Ladrao(nivel: Int = 1) : Classe(nome = "Ladrão", nivel = nivel) {
    override fun calcularAtaque(atributos: Atributos): Int {
        // Base de Ataque: Ladrão evolui mais lentamente. No nível 1 BA=1, no nível 2 ainda 1, nível 3 -> 2:contentReference[oaicite:46]{index=46}.
        // Vamos implementar uma progressão aproximada: BA = (nivel / 2) arredondado para cima + 0.
        val baseAtaque = if (nivel <= 1) 1 else Math.ceil(nivel / 2.0).toInt()
        val modForca = calcularModificador(atributos.forca)
        return baseAtaque + modForca
    }

    override fun habilidadeEspecial(): String {
        return "Ataque Furtivo – Se atacar despercebido, causa dano dobrado (x2) no 1º nível:contentReference[oaicite:47]{index=47}."
    }
}

class Mago(nivel: Int = 1) : Classe(nome = "Mago", nivel = nivel) {
    override fun calcularAtaque(atributos: Atributos): Int {
        // Base de Ataque: Mago no nível 1 tem BA 0, depois aumenta lentamente (nível 2 -> BA 1, nível 3 -> BA 1, nível 4 -> BA 2):contentReference[oaicite:48]{index=48}.
        // Implementação simples: BA = (nivel / 2) arredondado para baixo.
        val baseAtaque = (nivel - 1) / 2  // nível 1->0, 2->0, 3->1, 4->1, 5->2, etc.
        val modForca = calcularModificador(atributos.forca)
        return baseAtaque + modForca
    }

    override fun habilidadeEspecial(): String {
        return "Magias Arcanas – Pode lançar magias de 1º círculo; possui grimório com magias iniciais disponíveis:contentReference[oaicite:49]{index=49}:contentReference[oaicite:50]{index=50}."
    }

    override fun calcularDefesa(atributos: Atributos): Int {
        // Mago normalmente não pode usar armaduras (ou se usar, CA efetiva cai pela metade):contentReference[oaicite:51]{index=51}.
        // Aqui consideramos que está sem armadura, então usamos a implementação padrão de destreza.
        return super.calcularDefesa(atributos)
    }
}