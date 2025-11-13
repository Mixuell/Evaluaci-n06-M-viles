package com.tecsup.evaluacin06_carasas.data.repository

import com.tecsup.evaluacin06_carasas.data.local.CursoDao
import com.tecsup.evaluacin06_carasas.data.local.CursoEntity
import com.tecsup.evaluacin06_carasas.data.remote.CursoApiService

class CursoRepository(
    private val cursoDao: CursoDao,
    private val apiService: CursoApiService
) {

    suspend fun getCursosFromLocal(): List<CursoEntity> {
        return cursoDao.getAll()
    }

    suspend fun syncCursosFromApi() {
        val cursosApi = apiService.getCursos()
        val cursosEntity = cursosApi.map {
            CursoEntity(
                id = it.id,
                nombre = it.nombre,
                docente = it.docente,
                creditos = it.creditos,
                ciclo = it.ciclo
            )
        }
        cursoDao.deleteAll()
        cursoDao.insertAll(cursosEntity)
    }
}