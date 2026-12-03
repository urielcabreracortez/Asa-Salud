package com.example.asa_salud

import java.util.UUID

class ClaseRegistro {
     var id : String
    lateinit var userID : String
    lateinit var nombre : String
     var sistolica : String
     var diastolica : String
     var fecha : String
     var  nivel : String

    constructor(usuario: String, nombre: String, fecha: String, nivel : String, sistolica : String, diastolica : String ){
        this.userID = usuario
        this.nombre = nombre
        id = UUID.randomUUID().toString()
        this.fecha = fecha
        this.nivel = nivel
        this.sistolica = sistolica
        this.diastolica =diastolica

    }
    constructor( fecha: String, nivel : String, sistolica : String, diastolica : String ){
        id = UUID.randomUUID().toString()
        this.fecha = fecha
        this.nivel = nivel
        this.sistolica = sistolica
        this.diastolica =diastolica

    }



}