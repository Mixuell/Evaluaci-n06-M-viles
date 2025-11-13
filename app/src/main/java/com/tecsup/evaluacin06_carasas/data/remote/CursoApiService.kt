package com.tecsup.evaluacin06_carasas.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface CursoApiService {

    @GET("cursos")
    suspend fun getCursos(): List<Curso>

    companion object {
        private const val BASE_URL = "https://69142d6cf34a2ff1170e8195.mockapi.io/"

        fun create(): CursoApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(CursoApiService::class.java)
        }
    }
}