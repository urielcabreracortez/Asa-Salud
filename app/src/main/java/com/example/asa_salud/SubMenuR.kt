package com.example.asa_salud

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.View
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView

class SubMenuR: ComponentActivity() {

    lateinit var mytool:Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sub_menu_recomendaciones)


        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)
        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.Menu::class.java)
            startActivity(intent_inicio)
        })


    }


    fun NuevaRecomendacion(v:View){
        val card_listen = findViewById<CardView>(R.id.cvNuevaRecomendacion)
        card_listen.setOnClickListener {
            val intent_agenda = Intent(this, com.example.asa_salud.RecomendacionExt::class.java)
            startActivity(intent_agenda)
        }
    }


    fun BusquedaRecomendaciones(v:View){
        val card_listen = findViewById<CardView>(R.id.cvbusqueda)
        card_listen.setOnClickListener {
            val intent_citas_p = Intent(this, com.example.asa_salud.BuscarRecomendaciones::class.java)
            startActivity(intent_citas_p)
        }
    }
}


