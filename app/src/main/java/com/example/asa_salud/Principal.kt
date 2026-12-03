package com.example.asa_salud

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView

class Principal: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.avtivity_principal)
    }
    fun apoyador(v: View){
        val card_apoyo = findViewById<CardView>(R.id.cardApoyador)
        card_apoyo.setOnClickListener {
            val intent_apoyo = Intent(this, com.example.asa_salud.MainActivity::class.java)
            startActivity(intent_apoyo)
        }
    }
    fun solicitante (v: View){
        val card_solicitud = findViewById<CardView>(R.id.cardSolicitante)
        card_solicitud.setOnClickListener {
            val intent_solicitud = Intent(this, com.example.asa_salud.SesionSolicitante::class.java)
            startActivity(intent_solicitud)
        }
    }

}