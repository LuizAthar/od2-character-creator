package com.luiz.od2.model.atributos

class Atributos(
    var forca: Int,
    var destreza: Int,
    var constituicao: Int,
    var inteligencia: Int,
    var sabedoria: Int,
    var carisma: Int
) {
    override fun toString(): String {
        return "FOR=$forca, DES=$destreza, CON=$constituicao, INT=$inteligencia, SAB=$sabedoria, CAR=$carisma"
    }
}