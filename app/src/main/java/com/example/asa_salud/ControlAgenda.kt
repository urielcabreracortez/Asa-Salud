package com.example.asa_salud

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView

class ControlAgenda : ComponentActivity(){
    lateinit var mytool:Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_control_agenda)


        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)
        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.SaludEmocional::class.java)
            startActivity(intent_inicio)
        })


    }


    fun Agenda(v:View){
        val card_listen = findViewById<CardView>(R.id.cardAgenda)
        card_listen.setOnClickListener {
            val intent_agenda = Intent(this, com.example.asa_salud.AgendaCitas::class.java)
            startActivity(intent_agenda)
        }
    }


    fun ConsultarAgenda(v:View){
        val card_listen = findViewById<CardView>(R.id.cvCitasProgramadas)
        card_listen.setOnClickListener {
            val intent_citas_p = Intent(this, com.example.asa_salud.CitasPendientes::class.java)
          startActivity(intent_citas_p)
        }
    }
}