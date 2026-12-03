package com.example.asa_salud

import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.asa_salud.AdaptadorCanciones.ViewHolder
import com.example.asa_salud.databinding.ActivityAddBinding
import com.example.asa_salud.databinding.ActivityLibrosBinding
import com.example.asa_salud.databinding.ListaCancionesBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.ktx.Firebase

class Libros:ComponentActivity() {

    lateinit var progressDialog: ProgressDialog
    lateinit var auth : FirebaseAuth
    lateinit var Database:FirebaseDatabase
    lateinit var  rDatabase:DatabaseReference
    // variable para la vinculacion de vistas con binding
    private lateinit var binding: ActivityLibrosBinding
    lateinit var listView : ListView
    var  listaLibros: MutableList<String> = mutableListOf()
    lateinit var mytool: Toolbar
    lateinit var arrayAdapter: ArrayAdapter<*>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // inicializamos en onCreate el binding
        binding = ActivityLibrosBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_libros)

        // obtenemos una referencia a la vista para usar botones y textViews
        val view = binding.root
        setContentView(view)
        auth = FirebaseAuth.getInstance()
        Database = FirebaseDatabase.getInstance()
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.Biblioteca::class.java)
            startActivity(intent_inicio)
        })

        // inicializamos el progres dialog
        progressDialog = ProgressDialog(this)
        progressDialog.setTitle("Espere un Momento...")
        progressDialog.setCanceledOnTouchOutside(false)

        rDatabase = Database.getReference().child("Libreria")
        val postListener = object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                // aqui recuperamos_todo el arbol de la base de datos
                val datos = snapshot.getValue().toString()

                // aqui iteramos para ir recorriendo la biblioteca por libro
                for (postSnapshot in snapshot.children) {
                    // aqui recuperamos el nombre principal del libro
                    val nombre = postSnapshot.key.toString()
                    listaLibros.add(nombre)

                }
                //var number = listOf(datos)
                    Libreria(listaLibros)
            }
            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@Libros,"Falló la Consulta"+ error.message, Toast.LENGTH_LONG).show()
            }

        }
        rDatabase.addValueEventListener(postListener)

    }
fun startActivity(titulo:String){
    var btnConsulta : Button = findViewById<Button>(R.id.buttonConsultar)
    btnConsulta.setOnClickListener{
        val intent = Intent(this,DescargaLista::class.java)
        intent.putExtra("titulo",titulo)
        startActivity(intent)
    }


}

    fun Libreria(elementos:MutableList<String>){

        listView = findViewById<ListView>(R.id.listvLibros)
        val txtLibro = findViewById<TextView>(R.id.txtLibro)
        //arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,elementos)
        //binding.listvLibros.adapter = arrayAdapter
       var adapter = AdaptadorLibros(this,elementos)
        binding.listvLibros.adapter = adapter

        binding.listvLibros.setOnItemClickListener(AdapterView.OnItemClickListener{_,_,position,id->
            // con esto sabemos la posicion al igual que la posicios
            val item = adapter.getItem(position)
            //txtLibro.text = "la posicion es : ${item} y el nombre es :${elementos[position]}"
            txtLibro.text = "Título seleccionado :${elementos[position]}"
            startActivity(elementos[position])
        })

    }


}