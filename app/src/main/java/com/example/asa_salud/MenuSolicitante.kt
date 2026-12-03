package com.example.asa_salud

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView

class MenuSolicitante: ComponentActivity() {

    lateinit var mytool: Toolbar
    var datos = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_solicitante)

        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)
        val bundle = intent.extras
         datos = bundle?.getString("usuario").toString()
        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, SesionSolicitante::class.java)
            startActivity(intent_inicio)
        })
    }
    fun infoSolicitante(v:View){
        val card_listen = findViewById<CardView>(R.id.cardinfoSol)
        card_listen.setOnClickListener {
            val intent_expediente = Intent(this, com.example.asa_salud.InfoSolicitante::class.java)
            intent_expediente.putExtra("usuario",datos)
            startActivity(intent_expediente)
        }
    }
    fun salud_emocional(v:View){
        val card_listen = findViewById<CardView>(R.id.cardEmocional)
        card_listen.setOnClickListener {
            val intent_emocional = Intent(this, com.example.asa_salud.SaludEmocional::class.java)
            intent_emocional.putExtra("usuario",datos)
            startActivity(intent_emocional)
        }
    }
    fun actividades(v:View){
        val card_listen = findViewById<CardView>(R.id.cardActidivdad)
        card_listen.setOnClickListener {
            val intent_actividad = Intent(this, Biblioteca::class.java)
            startActivity(intent_actividad)
        }
    }
    fun directorio(v:View){
        val card_listen = findViewById<CardView>(R.id.cardDirectorio)
        card_listen.setOnClickListener {
            val intent_actividad = Intent(this, MenuSolicitante::class.java)
            startActivity(intent_actividad)
        }
    }

}
