package com.example.asa_salud

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.Menu
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.google.firebase.database.getValue


class MainActivity : ComponentActivity() {

    var txtUsuario: EditText? = null
    var txtPassword: EditText? = null

    lateinit var  progressBar: ProgressBar
    lateinit var dbReference: DatabaseReference
    lateinit var  database : FirebaseDatabase
    lateinit var auth: FirebaseAuth


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //rescatamos lo que ingresamos en los editText
        txtUsuario =  findViewById(R.id.txtUsuario)
        txtPassword =  findViewById(R.id.txtPassword)

        progressBar = findViewById(R.id.progressBar)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()






    }

    fun Entrar(){
        startActivity(Intent(this, com.example.asa_salud.Menu::class.java))
    }
    fun Registro(view: View){

        startActivity(Intent(this, Registro::class.java))

    }
    fun Recuperar(view: View){

        startActivity(Intent(this, RecuperarCuenta::class.java))
    }

    fun LoginUser(view: View){
        var usuario = txtUsuario?.text.toString()
        var password = txtPassword?.text.toString()
        if(!TextUtils.isEmpty(usuario) && !TextUtils.isEmpty(password)){
            progressBar.visibility = View.VISIBLE
            val user:FirebaseUser?=auth.currentUser
            val uid = user?.uid.toString()
            dbReference = database.getReference().child("Apoyadores")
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
                           // Toast.makeText(this@MainActivity,"El Usuario ${usuario} no existe", Toast.LENGTH_LONG).show()
                        }


                    }

                }

                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@MainActivity,"Falló la Consulta"+ error.message, Toast.LENGTH_LONG).show()
                }

            }
            dbReference.addValueEventListener(postListen)

            //--------------------------------



        }else {
            Toast.makeText(this@MainActivity,"Los campos NO deben estar Vacíos", Toast.LENGTH_LONG).show()
        }
    }
    fun validarpass(usuario:String,contra:String) {

        dbReference = database.getReference().child("Apoyadores").child(usuario).child("password")
        dbReference.get().addOnSuccessListener {
            // aqui recuperamos el correo
            var pass = it.value
            if (contra != null && contra.equals(pass)) {

                Entrar()

            } else {
                Toast.makeText(this@MainActivity, " Contraseña Incorrecta  ", Toast.LENGTH_LONG).show()
            }
            //Toast.makeText(this@MainActivity,"Correo: ${correo} ", Toast.LENGTH_LONG).show()
        }.addOnFailureListener { e ->

            Toast.makeText(
                this@MainActivity,
                "verifica tus datos ${e.message} ",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun Salir(v:View){
        startActivity(Intent(this, Principal::class.java))
    }
    // funcion de busqueda en la BD local
    fun Busqueda(view: View) {
        var conexion = SQLite(this, "usuarios", null, 1)
        var baseDatos = conexion.writableDatabase
        var usuario = txtUsuario?.text.toString()
        var password = txtPassword?.text.toString()
        if (usuario.isEmpty()==false && password.isEmpty() == false){
            val fila = baseDatos.rawQuery("select correo, password from registro where password = '$password' and correo = '$usuario' ", null)
            if (fila.moveToFirst() == true) {
                //txt1?.setText(fila.getString(0))
                //txt2?.setText(fila.getString(1))
                val btn_ingresar = findViewById<Button>(R.id.buttonIngresar)
                btn_ingresar.setOnClickListener {
                    val intent_menu = Intent(this, com.example.asa_salud.Menu::class.java)
                    startActivity(intent_menu)
                }
                baseDatos.close()
            }else{
                txtUsuario?.setText("")
                txtPassword?.setText("")
                Toast.makeText(this,"Usuario o Contraseña Incorrecto", Toast.LENGTH_LONG).show()
            }
        }else{
            Toast.makeText(this,"Los Campos Son Obligatorios", Toast.LENGTH_LONG).show()
        }

    }
}

