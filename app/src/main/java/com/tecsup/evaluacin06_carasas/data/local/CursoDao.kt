package com.tecsup.evaluacin06_carasas.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CursoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(cursos: List<CursoEntity>)

    @Query("SELECT * FROM cursos")
    suspend fun getAll(): List<CursoEntity>

    @Query("DELETE FROM cursos")
    suspend fun deleteAll()
}