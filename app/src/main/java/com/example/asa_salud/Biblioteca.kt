package com.example.asa_salud

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView

class Biblioteca: ComponentActivity() {
    lateinit var mytool: Toolbar



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_biblioteca)

       // consultaBD()

        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)
        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, MenuSolicitante::class.java)
            startActivity(intent_inicio)
        })

    }
    fun BibliotecaMusica(v:View){
        val card_listen = findViewById<CardView>(R.id.cardMusica)
        card_listen.setOnClickListener {
            val intent_reproductor = Intent(this, com.example.asa_salud.Musica::class.java)
            startActivity(intent_reproductor)
        }
    }


    fun BibliotecaLibros(v:View){
        val card_listen = findViewById<CardView>(R.id.cardLibros)
        card_listen.setOnClickListener {
            val intent_reproductor = Intent(this, com.example.asa_salud.Libros::class.java)
            startActivity(intent_reproductor)
        }
    }

    fun subir(v:View){
        val card_listen = findViewById<CardView>(R.id.cardCloudAdd)
        card_listen.setOnClickListener {
            val intent_reproductor = Intent(this, com.example.asa_salud.AgregarCancion::class.java)
            startActivity(intent_reproductor)
        }
    }
    //funcion para ver el menu hamburguesa
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_musica,menu)
        return super.onCreateOptionsMenu(menu)
    }
    // funcion para pasar entre opciones del menu hamburguesa
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            //R.id.action_agregar ->           startActivity(Intent(this, Storage::class.java))
            R.id.action_salud_bienestar ->   startActivity(Intent(this, Expediente::class.java))
            R.id.action_actividades ->       startActivity(Intent(this, Biblioteca::class.java))
            R.id.action_directorio ->        startActivity(Intent(this, Directorio::class.java))
            R.id.action_salud_emocional ->        startActivity(Intent(this, SaludEmocional::class.java))
            R.id.action_cerrar_sesion ->        startActivity(Intent(this, MainActivity::class.java))
        }
        return super.onOptionsItemSelected(item)
    }

}