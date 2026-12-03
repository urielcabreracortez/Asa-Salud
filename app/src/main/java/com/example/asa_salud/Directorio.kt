package com.example.asa_salud

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toolbar
import androidx.activity.ComponentActivity

class Directorio: ComponentActivity() {

    lateinit var mytool: Toolbar
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sub_menu_recomendaciones)
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.MenuSolicitante::class.java)
            startActivity(intent_inicio)
        })
    }
    // funcion para crear e inflar el menu de opciones
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu,menu)
        return super.onCreateOptionsMenu(menu)
    }
    // funcion para pasar entre opciones del menu hamburguesa
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.action_salud_bienestar ->   startActivity(Intent(this, Expediente::class.java))
            R.id.action_actividades ->       startActivity(Intent(this, Biblioteca::class.java))
            R.id.action_directorio ->        startActivity(Intent(this, Directorio::class.java))
            R.id.action_salud_emocional ->        startActivity(Intent(this, SaludEmocional::class.java))
            R.id.action_cerrar_sesion ->        startActivity(Intent(this, MainActivity::class.java))
        }
        return super.onOptionsItemSelected(item)
    }

}