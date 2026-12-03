package com.example.asa_salud


data class Paciente (
    var id : String = "",
    var casa:  String = "",
    var edad:  String = "",
    var telefono:  String = "" ,
    var  nombre : String = "",
    var genero : String = "" ,
    var enfermedad: String = "",
    var usuario:String="",
    var correo: String="",
    var password: String=""

){
    fun toMap(): Map <String, String>{
        return mapOf(
            "id" to id,
            "casa" to casa,
            "telefono" to telefono,
            "nombre" to nombre,
            "genero" to genero,
            "enfermedad" to enfermedad,
            "usuario" to usuario,
            "correo" to correo,
            "password" to password

        )
    }
}
