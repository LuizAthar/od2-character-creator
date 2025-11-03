package com.luiz.od2.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Insert
    suspend fun insert(character: CharacterEntity): Long

    @Query("SELECT * FROM characters ORDER BY id DESC")
    fun getAll(): Flow<List<CharacterEntity>>

    @Delete
    suspend fun delete(character: CharacterEntity)

    @Query("DELETE FROM characters WHERE id = :id")
    suspend fun deleteById(id: Long)
}
