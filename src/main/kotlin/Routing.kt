package com.coreia

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {

    routing {

        get("/") {
            call.respondText("CORE IA Backend funcionando")
        }

        get("/recordatorios") {

            val lista = listOf(
                Recordatorio(
                    id = 1,
                    titulo = "Tomar medicamento",
                    hora = "08:00"
                ),
                Recordatorio(
                    id = 2,
                    titulo = "Ir al médico",
                    hora = "11:00"
                )
            )

            call.respond(lista)
        }

        post("/emergencia") {

            val request = call.receive<EmergenciaRequest>()

            call.respond(
                HttpStatusCode.OK,
                EmergenciaResponse(
                    status = "ok",
                    mensaje = "Alerta registrada correctamente para ${request.usuario}"
                )
            )
        }
    }
}