package com.luiz.od2.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.luiz.od2.data.db.AppDatabase
import com.luiz.od2.data.db.CharacterDao
import com.luiz.od2.data.db.CharacterEntity
import com.luiz.od2.model.Personagem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CharacterViewModel(
    private val dao: CharacterDao
) : ViewModel() {

    // Flow -> StateFlow para Compose
    val characters = dao.getAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun saveFrom(personagem: Personagem) {
        val p = personagem
        val e = CharacterEntity(
            nome = if (p.nome.isBlank()) "SemNome" else p.nome,
            raca = p.raca.nome,
            classe = p.classe.nome,
            nivel = p.classe.nivel,
            forca = p.atributos.forca,
            destreza = p.atributos.destreza,
            constituicao = p.atributos.constituicao,
            inteligencia = p.atributos.inteligencia,
            sabedoria = p.atributos.sabedoria,
            carisma = p.atributos.carisma
        )
        viewModelScope.launch { dao.insert(e) }
    }

    fun deleteById(id: Long) {
        viewModelScope.launch { dao.deleteById(id) }
    }

    companion object {
        // Factory para criar o VM com o DAO correto (sem precisar de Hilt)
        fun provideFactory(context: Context): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val db = AppDatabase.getInstance(context.applicationContext)
                    return CharacterViewModel(db.characterDao()) as T
                }
            }
    }
}
