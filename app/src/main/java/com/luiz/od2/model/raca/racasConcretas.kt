package com.luiz.od2.model.raca

import com.luiz.od2.model.atributos.Atributos

class Humano : Raca(
    nome = "Humano",
    movimento = 9,
    infravisao = 0,  // humano não possui infravisão
    alinhamento = "Qualquer"
) {
    override fun aplicarModificacao(atributos: Atributos) {
        // Humanos não possuem modificadores fixos de atributos no OD2:contentReference[oaicite:21]{index=21}.
        // Poderia ser implementado algum bônus flexível (ex: +1 em um atributo à escolha e -1 em outro),
        // mas manteremos sem alteração.
    }
}

class Elfo : Raca(
    nome = "Elfo",
    movimento = 9,
    infravisao = 18,
    alinhamento = "Neutro"
) {
    override fun aplicarModificacao(atributos: Atributos) {
        // Elfos: +2 Destreza, -2 Constituição
        atributos.destreza += 2
        atributos.constituicao -= 2
    }
}

class Anao : Raca(
    nome = "Anão",
    movimento = 6,
    infravisao = 18,
    alinhamento = "Ordeiro"
) {
    override fun aplicarModificacao(atributos: Atributos) {
        // Anões: +2 Constituição, -2 Carisma
        atributos.constituicao += 2
        atributos.carisma -= 2
    }
}

class Orc : Raca(
    nome = "Orc",
    movimento = 9,
    infravisao = 18,
    alinhamento = "Caótico"
) {
    override fun aplicarModificacao(atributos: Atributos) {
        // Orcs: +2 Força, -2 Inteligência
        atributos.forca += 2
        atributos.inteligencia -= 2
    }
}