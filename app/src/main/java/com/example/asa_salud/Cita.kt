package com.example.asa_salud

data class Cita(
    var id: String = "",
    var fecha: String = "",
    var hora: String = "",
    var nombre : String = ""

){

    fun toMap(): Map <String, String>{
        return mapOf(
            "fecha" to fecha,
            "hora" to hora,
            "nombre" to nombre
        )
    }


}
