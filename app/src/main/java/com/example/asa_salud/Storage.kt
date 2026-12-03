package com.example.asa_salud

import android.app.ProgressDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.activity.ComponentDialog
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.cardview.widget.CardView
import com.example.asa_salud.databinding.ActivityStorageBinding
import com.google.firebase.auth.FirebaseAuth

class Storage: ComponentActivity() {
    lateinit var mytool: Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_storage)



        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)
        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.Musica::class.java)
            startActivity(intent_inicio)
        })
    }
fun DescargaLista(v:View){
    val card_listen = findViewById<CardView>(R.id.cardCloudDownload)
    card_listen.setOnClickListener {
        val intent_reproductor = Intent(this, com.example.asa_salud.DescargaLista::class.java)
        startActivity(intent_reproductor)
    }
}
    fun agregar_cancion(v:View){
        val card_listen = findViewById<CardView>(R.id.cardCloudAdd)
        card_listen.setOnClickListener {
            val intent_reproductor = Intent(this, com.example.asa_salud.AgregarCancion::class.java)
            startActivity(intent_reproductor)
        }
    }
    fun salir(v:View){
        val card_listen = findViewById<CardView>(R.id.cardSalir)
        card_listen.setOnClickListener {
            val intent_reproductor = Intent(this, com.example.asa_salud.MainActivity::class.java)
            startActivity(intent_reproductor)
        }
    }



}