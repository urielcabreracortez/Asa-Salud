package com.example.asa_salud


import android.content.Intent
import android.media.MediaFormat
import android.media.MediaPlayer
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.asa_salud.databinding.ActivityLibrosBinding
import com.example.asa_salud.databinding.ActivityReproductorBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.FileDownloadTask
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.ktx.storage
import java.io.File


class Musica:  ComponentActivity() {

    lateinit var cancionActual:String
    lateinit var mytool: Toolbar
    lateinit var Database: FirebaseDatabase
    lateinit var  rDatabase: DatabaseReference
    lateinit var auth : FirebaseAuth
    var  listaLibros: ArrayList<String> = arrayListOf()
    private lateinit var binding: ActivityReproductorBinding
    lateinit var storage : FirebaseStorage
    lateinit var stReference: StorageReference


    val ficheroDescripcion by lazy{
        assets.openFd(cancionActual)

    }

    val mediaP by lazy {
        val media = MediaPlayer()
        media.setDataSource(
            ficheroDescripcion.fileDescriptor,
            ficheroDescripcion.startOffset,
            ficheroDescripcion.length
        )
        ficheroDescripcion.close()
        media.prepare()
        media
    }
    val controllers by lazy{
        listOf(R.id.btnPrev,R.id.btnStop, R.id.btnPlay, R.id.btnNext).map{
            findViewById<Button>(it)
        }
    }

    object control{
        val prev = 0
        val stop = 1
        val play = 2
        val next = 3
    }
    val Cancion by lazy{
        findViewById<TextView>(R.id.nombreCancion)
    }


    val listaCanciones by lazy{

        val fichero = assets.list("")?.toList() ?: listOf()
        // aqui manipulamos el tipo de formato que deseamos reproducir
       // fichero.filter { it.contains("") }
        fichero.filter { it.contains("mp3") }

    }
    var cancionActualIndex = 0
        set(value){
            var valor =if(value == -1){
                listaCanciones.size -1
            }else{
                value%listaCanciones.size
            }
            field = valor
            cancionActual =listaCanciones[valor]
        }

    /*fun Libreria(elementos:MutableList<String>){

        //listView = findViewById<ListView>(R.id.listv)
        val txtLibro = findViewById<TextView>(R.id.txtMusic)
        //arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,elementos)
        //binding.listvLibros.adapter = arrayAdapter
        var adapter = AdaptadorLibros(this,elementos)
        binding.listv.adapter = adapter

        binding.listv.setOnItemClickListener(AdapterView.OnItemClickListener{_,_,position,id->
            // con esto sabemos la posicion al igual que la posicios
            val item = adapter.getItem(position)
            //txtLibro.text = "la posicion es : ${item} y el nombre es :${elementos[position]}"
            txtLibro.text = "Título seleccionado :${elementos[position]}"
            //startActivity(elementos[position])
        })

    }*/


    fun consultaBD(){
        // creamos la instancia para la DB y auth
        auth = FirebaseAuth.getInstance()
        Database = FirebaseDatabase.getInstance()

        rDatabase = Database.getReference().child("Audioteca")
        val postListener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // aqui recuperamos_todo el arbol de la base de datos
                //val datos = snapshot.getValue().toString()

                // aqui iteramos para ir recorriendo la biblioteca por libro
                for (postSnapshot in snapshot.children) {
                    // aqui recuperamos el nombre principal del libro
                    val nombre = postSnapshot.key.toString()
                    listaLibros.add(nombre)

                }
             //   Toast.makeText(this@Musica, " Lista tiene antes de mandarlo: ${listaLibros}",Toast.LENGTH_LONG).show()
                    onStart(listaLibros.toList())
                    BusquedaStorageLista(listaLibros)

            }
            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@Musica,"Falló la Consulta"+ error.message, Toast.LENGTH_LONG).show()
            }

        }
        rDatabase.addValueEventListener(postListener)
    }
    fun BusquedaStorageLista(mutableList: MutableList<String>){
        var index = 0
        var titulo = ""
        var objetos : MutableList<File> = mutableListOf()
       // Toast.makeText(this,"antes de Storage:  tiene : ${mutableList[0]}",Toast.LENGTH_LONG).show()
        Cancion.text = mutableList[0]
        val localFi = File.createTempFile(mutableList[0],"*")
        // declaramos una instancia a firebase storage
        storage = FirebaseStorage.getInstance()
        stReference = storage.getReference().child("Audioteca")
        stReference.child(mutableList[0]).getFile(localFi).addOnSuccessListener {



        }


      //Toast.makeText(this,"tengo los objetos de Storage: ${objetos.size}",Toast.LENGTH_LONG).show()

    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReproductorBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_reproductor)
        val view = binding.root
        setContentView(view)

        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)
        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.Biblioteca::class.java)
            startActivity(intent_inicio)
        })

        controllers[control.play].setOnClickListener(this::playClick)
        controllers[control.stop].setOnClickListener(this::stopClick)
        controllers[control.prev].setOnClickListener(this::prevClick)
        controllers[control.next].setOnClickListener(this::nextClick)

        cancionActual = listaCanciones[cancionActualIndex]
        Cancion.text = cancionActual
        //Cancion.text ="Banda_Los_Recoditos_No_le_hago_falta_Con_letra_.mp3"
        //mediaP.start()
        consultaBD()


    }

     fun onStart(elementos: List<String>) {
        super.onStart()
        findViewById<RecyclerView>(R.id.rv).apply { adapter = AdaptadorCanciones(elementos,this@Musica)//listaCanciones
            layoutManager = LinearLayoutManager(this@Musica)
        }


    }
    fun playClick(v:View){
        if(!mediaP.isPlaying){
            mediaP.start()
            Cancion.visibility = View.VISIBLE
           // controllers[control.play].setOnClickListener(R.drawable.pause)
        }else{
            mediaP.pause()
            //controllers[control.play].setBackgroundResource(R.drawable.pause)
        }
    }
    fun stopClick(v:View){
        if(mediaP.isPlaying){
            mediaP.pause()
            Cancion.visibility = View.INVISIBLE
        }
        mediaP.seekTo(0)
    }
    fun nextClick(v:View){
        cancionActualIndex++
        refreshSong()
    }
    fun prevClick(v:View){
        cancionActualIndex--
        refreshSong()
    }

    fun refreshSong(){
        mediaP.reset()
        val fd = assets.openFd(cancionActual)
        mediaP.setDataSource(
            fd.fileDescriptor,
            fd.startOffset,
            fd.length
        )
        ficheroDescripcion.close()
        mediaP.prepare()
        playClick(controllers[control.play])
        Cancion.text =cancionActual
    }




}

private fun <E> MutableCollection<E>.add(element: FileDownloadTask) {

}


