package com.example.asa_salud

data class Recomendacion(
    var id: String = "",
    var fecha: String = "",
    var nombre: String = "",
    var edad: String = "",
    var genero: String = "",
    var enfermedad: String = "",
    var recomendacion: String = ""
){
    fun toMap(): Map <String, String>{
        return mapOf(
            "id" to id,
            "fecha" to fecha,
            "nombre" to nombre,
            "edad" to edad,
            "genero" to genero,
            "enfermedad" to enfermedad,
            "recomendacion" to recomendacion

        )
    }
}
