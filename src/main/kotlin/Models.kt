package com.coreia

import kotlinx.serialization.Serializable

@Serializable
data class Recordatorio(
    val id: Int,
    val titulo: String,
    val hora: String
)

@Serializable
data class EmergenciaRequest(
    val usuario: String,
    val mensaje: String
)

@Serializable
data class EmergenciaResponse(
    val status: String,
    val mensaje: String
)