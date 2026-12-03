package com.example.asa_salud

data class ExpedienteObj(
    var id: String = "",
    var fecha: String = "",
    var hora: String ="",
    var nombre: String = "",
    var sistolica: String = "",
    var diastolica: String = "",
    var nivel: String = "",
    var sintoma: String = "",
    var usuario: String = ""
) {
    fun toMap(): Map<String, String> {
        return mapOf(
            "nombre" to nombre,
            "usuarioID" to usuario,
            "sistolica" to sistolica,
            "diastolica" to diastolica,
            "hora" to hora,
            "fecha" to fecha,
            "nivel" to nivel,
            "sintoma" to sintoma,
            "id" to id,

            )
    }


}
