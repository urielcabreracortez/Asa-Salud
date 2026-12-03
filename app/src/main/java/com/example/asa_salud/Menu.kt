package com.example.asa_salud

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView

class Menu: ComponentActivity() {
    lateinit var mytool: Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, MainActivity::class.java)
            startActivity(intent_inicio)
        })
    }

    fun agenda(v:View){
        val card_listen = findViewById<CardView>(R.id.cardAgenda)
        card_listen.setOnClickListener {
            val intent_reproductor = Intent(this, com.example.asa_salud.PendientesApoyador::class.java)
            startActivity(intent_reproductor)
        }
    }
    fun recomendacionExt(v:View){
        val card_listen = findViewById<CardView>(R.id.cardRecomendaciones)
        card_listen.setOnClickListener {
            val intent = Intent(this, SubMenuR::class.java)
            startActivity(intent)
        }
    }
    fun calendarioCitas(v:View){
        val card_listen = findViewById<CardView>(R.id.cardCalendarioCitas)
        card_listen.setOnClickListener {
            val intent_reproductor = Intent(this, CalendarioCitas::class.java)
            startActivity(intent_reproductor)
        }
    }
    fun cerrarSesion(v:View){
        val card_listen = findViewById<CardView>(R.id.cardSalir)
        card_listen.setOnClickListener {
            val intent_reproductor = Intent(this, Principal::class.java)
            startActivity(intent_reproductor)
        }
    }


}