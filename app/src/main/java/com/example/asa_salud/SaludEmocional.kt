package com.example.asa_salud

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView

class SaludEmocional: ComponentActivity() {


    var datos=""
    lateinit var txtNombre: TextView
    lateinit var mytool: Toolbar

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_salud)
        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)

        txtNombre = findViewById(R.id.txtNombreCompleto)

        // rcuperamos los datos del activity anterior
        val bundle = intent.extras
        // aqui lo que se esta recuperando es el nombre del usuario
        datos = bundle?.getString("usuario").toString()
        txtNombre.setText(datos)

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.MenuSolicitante::class.java)
            startActivity(intent_inicio)
        })
    }
    fun Monitoreo(v:View){
        val card_listen = findViewById<CardView>(R.id.cardMonitoreo)
        card_listen.setOnClickListener {
            val intent_expediente = Intent(this, com.example.asa_salud.TestSolicitante::class.java)
            intent_expediente.putExtra("usuario",datos)
            startActivity(intent_expediente)
        }
    }
    fun Consulta(v:View){
        val card_listen = findViewById<CardView>(R.id.cardConsultar)
        card_listen.setOnClickListener {
            val intent_expediente = Intent(this, com.example.asa_salud.Expediente::class.java)
             intent_expediente.putExtra("usuario",datos)
            startActivity(intent_expediente)
        }
    }

    fun AgendaSolicitante(v:View){
        val card_listen = findViewById<CardView>(R.id.cardAgenda)
        card_listen.setOnClickListener {
            val intent_expediente = Intent(this, ControlAgenda::class.java)
            intent_expediente.putExtra("usuario",datos)
            startActivity(intent_expediente)
        }
    }

}