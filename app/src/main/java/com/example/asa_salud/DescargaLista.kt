package com.example.asa_salud

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.ProgressDialog
import android.content.ContentValues.TAG
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.core.content.PackageManagerCompat.LOG_TAG
import com.google.android.gms.tasks.OnSuccessListener
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener

import com.google.firebase.ktx.Firebase
import com.google.firebase.storage.FileDownloadTask
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.ListResult
import com.google.firebase.storage.StorageReference
import com.google.firebase.storage.ktx.storage
import com.google.firebase.storage.component1
import com.pdfview.PDFView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext

import java.io.File




class DescargaLista: ComponentActivity() {
    lateinit var progressDialog: ProgressDialog
    lateinit var storage : FirebaseStorage
    lateinit var auth : FirebaseAuth
    lateinit var stReference: StorageReference
    lateinit var pdfView: PDFView
    lateinit var mytool: Toolbar


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_download)
        // declaramos una instancia a firebase storage
       storage = FirebaseStorage.getInstance()
        auth= FirebaseAuth.getInstance()
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)
        var btnDownload = findViewById<Button>(R.id.btnDown)

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.Libros::class.java)
            startActivity(intent_inicio)
        })
        // inicializamos el progres dialog
        progressDialog = ProgressDialog(this)
        progressDialog.setTitle("Espere un Momento...")
        progressDialog.setCanceledOnTouchOutside(false)

        // rcuperamos los datos del activity anterior
        val bundle = intent.extras
        val datos = bundle?.getString("titulo")


        btnDownload.setOnClickListener{
             if (datos != null) {
                    authUser(datos)
            }else{
            progressDialog.dismiss()
            Toast.makeText(this,"Hubo un error, titulo buscado: ${datos}",Toast.LENGTH_LONG).show()
            }
        }

    }
    fun authUser(datos:String){

        val user = auth.currentUser
        updateUI(user)
        val uid = user?.uid
        if(user != null){
            auth.updateCurrentUser(user)
            val correo = user.email
            progressDialog.dismiss()
            Toast.makeText(this,"El Usuario con correo: ${correo} ha sido Autenticado",Toast.LENGTH_LONG).show()
            downloadList(datos)
        }else{
            progressDialog.dismiss()
            Toast.makeText(this,"El Usuario con uid: ${uid} no está Autenticado",Toast.LENGTH_LONG).show()
        }
    }

    private fun updateUI(user: FirebaseUser?) {

    }

fun downloadList(titulo: String){


    pdfView = findViewById(R.id.pdfView)
    stReference = storage.getReference().child("Libreria")

    val gsReference = storage.getReferenceFromUrl("gs://login-516ea.appspot.com/Lista/1729716443698")
    val httpReference = storage.getReferenceFromUrl("https://firebasestorage.googleapis.com/v0/b/login-516ea.appspot.com/o/Lista%2Fprueba%20de%20archivo?alt=media&token=5ffbdcf2-27b5-40c9-b5f3-e205b00e8902")
    val localFi = File.createTempFile("Libros","*")
    stReference.child(titulo).getFile(localFi).addOnSuccessListener {

        pdfView.fromFile(localFi).show()


    }.addOnFailureListener{e->
        progressDialog.dismiss()
        Toast.makeText(this,"Falló la Descarga de Storage: ${e.message} ",Toast.LENGTH_LONG).show()
            }

}

}


