package com.example.asa_salud

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class SesionSolicitante : ComponentActivity(){


    var txtUsuario: EditText? = null
    var txtPassword: EditText? = null

    lateinit var  progressBar: ProgressBar
    lateinit var dbReference: DatabaseReference
    lateinit var  database : FirebaseDatabase
    lateinit var auth: FirebaseAuth


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sesion_solicitante)

        //rescatamos lo que ingresamos en los editText
        txtUsuario =  findViewById(R.id.txtUsuario)
        txtPassword =  findViewById(R.id.txtPassword)

        progressBar = findViewById(R.id.progressBar)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
    }

    fun Entrar(user:String){
        Toast.makeText(this@SesionSolicitante,"Entrando: ${user}", Toast.LENGTH_LONG).show()
            val intent = Intent(this,MenuSolicitante::class.java)
            intent.putExtra("usuario",user)
            startActivity(intent)


    }
    fun Registro(view: View){

        startActivity(Intent(this, RegistroSolicitantes::class.java))

    }
    fun Recuperar(view: View){

        startActivity(Intent(this, RecuperarCuenta::class.java))
    }
    fun Salir(v:View){
        startActivity(Intent(this, Principal::class.java))
    }
    fun LoginUser(view: View){
        var usuario = txtUsuario?.text.toString()
        var password = txtPassword?.text.toString()
        if(!TextUtils.isEmpty(usuario) && !TextUtils.isEmpty(password)){
            progressBar.visibility = View.VISIBLE
            val user: FirebaseUser?=auth.currentUser
          //  val uid = user?.providerId.toString()
            // vamos a buscar el User Id para corroborar los datos y poder dar acceso
            dbReference = database.getReference().child("Solicitantes")
            val postListen: ValueEventListener
            postListen = object : ValueEventListener{
                override fun onDataChange(snapshot: DataSnapshot) {
                    // aqui recuperamos_todo el arbol de la base de datos
                  //  val datos = snapshot.getValue().toString()

                    // aqui iteramos para ir recorriendo la biblioteca por usuarios
                    for (postSnapshot in snapshot.children) {
                        // aqui recuperamos el nombre principal del libro
                        val usId = postSnapshot.key.toString()
                        if (usId.equals(usuario)){

                            validarpass(usId,password)
                            break
                        }else {
                            //Toast.makeText(this@SesionSolicitante,"El Usuario ${usuario} no existe", Toast.LENGTH_LONG).show()
                        }


                    }

                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@SesionSolicitante,"Falló la Consulta"+ error.message, Toast.LENGTH_LONG).show()
                }

            }
            dbReference.addValueEventListener(postListen)

            //--------------------------------



        }else {
            Toast.makeText(this@SesionSolicitante,"Los campos NO deben estar Vacíos", Toast.LENGTH_LONG).show()
        }

    }
    fun validarpass(usuario:String,contra:String) {

        dbReference = database.getReference().child("Solicitantes").child(usuario).child("password")
        dbReference.get().addOnSuccessListener {
                        // aqui recuperamos el correo
                        var pass = it.value
                        if (contra != null && contra.equals(pass)) {

                            Entrar(usuario)

                        } else {
                            Toast.makeText(
                                this@SesionSolicitante,
                                " Contraseña Incorrecta  ",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                        //Toast.makeText(this@MainActivity,"Correo: ${correo} ", Toast.LENGTH_LONG).show()
                    }.addOnFailureListener { e ->

                        Toast.makeText(
                            this@SesionSolicitante,
                            "verifica tus datos ${e.message} ",
                            Toast.LENGTH_LONG
                        ).show()
                    }
        }
    }