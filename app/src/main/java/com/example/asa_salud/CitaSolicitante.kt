package com.example.asa_salud




data class CitaSolicitante(
    var id : String = "",
    var sintomas : String = "",
    var consulta : String = "" ,// aqui va el tipo de consulta PRESENCIAL O  LINEA
    var  apoyador : String = "",
    var fecha : String = "" ,
    var hora : String = "",
    var paciente:String=""


){
    fun toMap(): Map <String, String>{
        return mapOf(
            "fecha" to fecha,
            "hora" to hora,
            "apoyador" to apoyador,
            "sintomas" to sintomas,
            "consulta" to consulta,
            "paciente" to paciente
        )
    }

}
