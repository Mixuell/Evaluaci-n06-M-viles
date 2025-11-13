package com.tecsup.evaluacin06_carasas.data.remote

import com.google.gson.annotations.SerializedName

/**
 * Modelo de datos para representar un Curso desde la API
 * Los campos deben coincidir con el JSON de la respuesta
 */
data class Curso(
    @SerializedName("id")
    val id: Int,

    @SerializedName("nombre")
    val nombre: String,

    @SerializedName("docente")
    val docente: String,

    @SerializedName("creditos")
    val creditos: Int,

    @SerializedName("ciclo")
    val ciclo: String
)

/**
 * EJEMPLO DE JSON QUE ESPERA ESTE MODELO:
 *
 * [
 *   {
 *     "id": 1,
 *     "nombre": "Desarrollo de Aplicaciones Móviles",
 *     "docente": "Juan Gómez",
 *     "creditos": 4,
 *     "ciclo": "III"
 *   },
 *   {
 *     "id": 2,
 *     "nombre": "Base de Datos Avanzadas",
 *     "docente": "María López",
 *     "creditos": 3,
 *     "ciclo": "IV"
 *   }
 * ]
 */