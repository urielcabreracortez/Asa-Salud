package com.example.asa_salud

import android.app.ProgressDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.contract.ActivityResultContracts
import com.example.asa_salud.databinding.ActivityAddBinding
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.UploadTask

class AgregarCancion: ComponentActivity() {
    // variable para la vinculacion de vistas con binding
    private lateinit var binding: ActivityAddBinding
    lateinit var mytool:Toolbar
    lateinit var firebaseAuth : FirebaseAuth
    lateinit var progressDialog: ProgressDialog
    var categoria = ""
    var catBiblioteca = ""
    var rutamp3 = ""
    var ref = ""
    var musicUri: Uri?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // inicializamos en onCreate el binding
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_add)
        // obtenemos una referencia a la vista para usar botones y textViews
         val view = binding.root
         setContentView(view)


        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)
        // cargamos la base de datos
        firebaseAuth = FirebaseAuth.getInstance()
        // inicializamos el spinner
        spiner_opciones()
        spinner_biblioteca()



        // inicializamos el progres dialog
        progressDialog = ProgressDialog(this)
        progressDialog.setTitle("Espere un Momento...")
        progressDialog.setCanceledOnTouchOutside(false)

        binding.btnSeleccionarArchivo.setOnClickListener{
           ElegirCancion()
        }
        binding.btnSubir.setOnClickListener{
           validarInformacion()
        }



        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.Storage::class.java)
            startActivity(intent_inicio)
        })


    }


fun spinner_biblioteca(){
    val spin : Spinner = findViewById(R.id.spinner_biblioteca)
    val item = resources.getStringArray(R.array.categoria_biblioteca)
    val adapter = ArrayAdapter(this,R.layout.spinner_item,item)
    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
    spin.adapter=adapter

    spin.onItemSelectedListener = object: AdapterView.OnItemSelectedListener{
        override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
            val selectedItem = item[position]
            catBiblioteca  = selectedItem.toString()
            Toast.makeText(this@AgregarCancion,"Has seleccionado: ${catBiblioteca}",Toast.LENGTH_LONG).show()


        }

        override fun onNothingSelected(parent: AdapterView<*>?) {
            Toast.makeText(this@AgregarCancion,"Porfavor Seleccione una Opcion",Toast.LENGTH_LONG).show()
        }
    }

}

    fun spiner_opciones (){
        val spinner : Spinner = findViewById(R.id.spinner_categoria)
        //val items = listOf("opcion1","opcion2")
        val items = resources.getStringArray(R.array.categoria_array)
        val adapter =  ArrayAdapter(this, R.layout.spinner_item,items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        spinner.onItemSelectedListener = object: AdapterView.OnItemSelectedListener{
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedItem = items[position]
                categoria = selectedItem.toString()
                Toast.makeText(this@AgregarCancion,"Has seleccionado: ${categoria}",Toast.LENGTH_LONG).show()


            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                Toast.makeText(this@AgregarCancion,"Porfavor Seleccione una Opcion",Toast.LENGTH_LONG).show()
            }
        }


    }
// funcion para validar la información
    var titulo = ""
    private fun validarInformacion() {
        titulo = binding.txtTituloCancion.text.toString().trim()
        //categoria = binding.tvCategoriaSpinner.text.toString().trim()

        if(titulo.isEmpty()){
            Toast.makeText(this,"Agregar un Titulo ",Toast.LENGTH_LONG).show()
        }else if (categoria.isEmpty()) {
            Toast.makeText(this, "Seleccione Categoría  ", Toast.LENGTH_LONG).show()
        }else if (catBiblioteca.isEmpty()){
            Toast.makeText(this, "Seleccione una Biblioteca  ", Toast.LENGTH_LONG).show()
        }else if (musicUri == null){
            Toast.makeText(this,"Adjunte un Archivo  ",Toast.LENGTH_LONG).show()
        }else{
            subirCancionStorage()
        }
    }

    private fun subirCancionStorage() {
        progressDialog.setMessage("Subiendo archivo")
        progressDialog.show()

        // el tiempo sera el id que tendra el archivo de  la cancion
        val tiempo = System.currentTimeMillis()
        if( catBiblioteca == "Libro"){
            // ruta donde almacenaremos los libros
            rutamp3 = "Libreria/$titulo"
        }else if(catBiblioteca == "Audio"){
            // ruta donde almacenaremos los libros
            rutamp3 = "Audioteca/$titulo"
        }else{
            // ruta donde almacenaremos los libros
            rutamp3 = "Otros/$titulo"
        }

        val storageReference = FirebaseStorage.getInstance().getReference(rutamp3)

        storageReference.putFile(musicUri!!)
            .addOnSuccessListener { tarea ->
                val uriTask : Task<Uri> = tarea.storage.downloadUrl
                while(!uriTask.isSuccessful);
                    val Urlmp3Subido = "${uriTask.result}"
                Subirmp3BD(Urlmp3Subido,tiempo)


            }
            .addOnFailureListener{e->
                Toast.makeText(this,"Falló la Subida del archivo: ${e.message} ",Toast.LENGTH_LONG).show()

            }
    }

    private fun Subirmp3BD(urlmp3Subido: String, tiempo: Long) {
        progressDialog.setMessage("Subiendo archivo a la Base de Datos")
        // este es el uid del usuario que subira el archivo
        val uid = firebaseAuth.uid
        val hashMap : HashMap<String, Any> = HashMap()
        hashMap["uid"]= "$uid"
        hashMap["id"]= "$titulo"
        //hashMap["id"]= "$tiempo"
        hashMap["titulo"]= titulo
        hashMap["categoría"]= categoria
        hashMap["url"]= urlmp3Subido
        hashMap["tiempo"] = tiempo
        hashMap["contadorEscuchas"] = 0
        hashMap["contadorDescargas"] = 0
        if( catBiblioteca == "Libro"){
            // ruta donde almacenaremos los libros
            ref = "Libreria"
        }else if(catBiblioteca == "Audio"){
            // ruta donde almacenaremos los libros
            ref = "Audioteca"
        }else{
            // ruta donde almacenaremos los libros
            ref = "Otros"
        }
        val referencia = FirebaseDatabase.getInstance().getReference(ref)//ListaCanciones
        referencia.child("$titulo")//tiempo
            .setValue(hashMap)
            .addOnSuccessListener{
                progressDialog.dismiss()
                Toast.makeText(this,"Archivo ${titulo } subido a la Base de Datos con Éxito ",Toast.LENGTH_LONG).show()
                binding.txtTituloCancion.setText("")
               // binding.spinnerCategoria.selectedItem.toString()
                musicUri = null

            }
            .addOnFailureListener{e->
                progressDialog.dismiss()
                Toast.makeText(this,"Falló la Subida del archivo: ${e.message} ",Toast.LENGTH_LONG).show()
            }

    }

    // funcion par acceder a nuestro dispositivo
    fun ElegirCancion ( ){
        val intent= Intent()
        if( catBiblioteca == "Libro"){
            intent.type ="application/pdf"
        }else if(catBiblioteca == "Audio"){
            intent.type ="audio/*"
        }else{
            progressDialog.dismiss()
            Toast.makeText(this,"Seleccione primero una biblioteca",Toast.LENGTH_LONG).show()
        }
        // acepta cargar formatos de video
        //intent.type = "video/mp4"
        // subir un archivo de audio mp3 convertido a .acc
       //audio/aac/mpeg para mp3application/pdf
        intent.action = Intent.ACTION_OPEN_DOCUMENT
        cancionActivityRL.launch(intent)
    }
    // actividad para seleccionar la cancion
    val cancionActivityRL = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
        ActivityResultCallback<ActivityResult>{ resultado ->
            if(resultado.resultCode == RESULT_OK){
                musicUri = resultado.data!!.data
            }else{
                Toast.makeText(this,"Cancelado", Toast.LENGTH_LONG).show()
            }

        }
    )




}