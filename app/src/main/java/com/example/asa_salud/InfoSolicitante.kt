package com.example.asa_salud

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.ContextThemeWrapper
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.values

class InfoSolicitante: ComponentActivity() {
    lateinit var mytool: Toolbar
    var txtUsuario: TextView? = null
    var txtCorreo: TextView? = null
    var txtEnfermedad: TextView? = null
    var txtTelefono: TextView? = null
    var txtGenero: TextView? = null
    var edtCasa: EditText? = null
    var edtEdad: EditText? = null
    lateinit var btnActualizar: Button
    lateinit var btnExpediente:Button
    lateinit var btnMostrar:Button

    lateinit var dbReference: DatabaseReference
    lateinit var database: FirebaseDatabase
    lateinit var auth: FirebaseAuth
    var mensaje = ""
    var datos = ""
    var nombre = ""
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info_solicitante)
        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)


        txtUsuario = findViewById(R.id.txtNombreUser)
        txtEnfermedad = findViewById(R.id.txtSintoma)
        txtCorreo = findViewById(R.id.txtCorreo)
        txtTelefono = findViewById(R.id.txtCel)
        txtGenero = findViewById(R.id.txtGenero)

        edtCasa = findViewById(R.id.edtTel)
        edtEdad = findViewById(R.id.edtEdad)
        btnActualizar = findViewById(R.id.btnActualizar)
        btnExpediente = findViewById(R.id.btnTest)
        btnMostrar = findViewById(R.id.btnMostrarInfo)

        database = FirebaseDatabase.getInstance()

        // rcuperamos los datos del activity anterior
        val bundle = intent.extras
        datos = bundle?.getString("usuario").toString()

if ( datos == null ){
    mostrarInfo()
}else {
    consultaBD(datos.toString())
}

        btnMostrar.setOnClickListener{
            mostrarInfo()
        }
        btnExpediente.setOnClickListener{

            val intent_exp= Intent(this,SaludEmocional::class.java)
            intent_exp.putExtra("usuario",nombre)
            startActivity(intent_exp)
        }

        btnActualizar.setOnClickListener {

            var casa = edtCasa?.text.toString()
            var edad = edtEdad?.text.toString()
            val userBD = dbReference.child(datos.toString())
            if (TextUtils.isEmpty(casa) && TextUtils.isEmpty(edad)) {

                mensaje = "No has Complementado tu información"
                alertDialog(this@InfoSolicitante,mensaje)

            } else {

                userBD.child("casa").setValue(casa)
                userBD.child("edad").setValue(edad)
                mensaje = "Sus datos han sido Actualizados"
                alertDialog(this,mensaje)

            }

        }
        //txtUsuario?.setText(datos)
        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, MenuSolicitante::class.java)
            startActivity(intent_inicio)
        })


    }

    fun consultaBD(id: String){
        // auth = FirebaseAuth.getInstance()
     //   database = FirebaseDatabase.getInstance()
        var casa = ""
        var edad = ""
        // vamos a buscar el User Id para corroborar los datos y poder dar acceso
        dbReference = database.getReference().child("Solicitantes")
        val postListen: ValueEventListener
        postListen = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // aqui recuperamos_todo el arbol de la base de datos
                //  val datos = snapshot.getValue().toString()

                // aqui iteramos para ir recorriendo la biblioteca por usuarios
                for (postSnapshot in snapshot.children) {
                    // aqui recuperamos el nombre principal
                    val usId = postSnapshot.key.toString()
                 //   Toast.makeText(this@InfoSolicitante,"  Usuario en BD ${usId} consulta: ${id}", Toast.LENGTH_LONG).show()
                    if (usId.equals(id)){
                         nombre =  postSnapshot.child("nombre").value.toString()
                        var enfermedad = postSnapshot.child("enfermedad").value.toString()
                        var correo = postSnapshot.child("correo").value.toString()
                        var celular =postSnapshot.child("telefono").value.toString()
                        var genero = postSnapshot.child("genero").value.toString()
                        if(postSnapshot.child("casa").exists() && postSnapshot.child("edad").exists()){
                             casa = postSnapshot.child("casa").value.toString()
                             edad = postSnapshot.child("edad").value.toString()
                        }else{
                            mensaje = "Falta información por registrar"
                            alertDialog(this@InfoSolicitante,mensaje)
                        }
                        txtUsuario?.setText(nombre)
                        txtEnfermedad?.setText(enfermedad.toString())
                        txtCorreo?.setText(correo.toString())
                        txtTelefono?.setText(celular.toString())
                        txtGenero?.setText(genero.toString())
                        edtEdad?.setText(edad)
                        edtCasa?.setText(casa)
                        //break
                    }else {
                       // mostrarInfo()
                       // Toast.makeText(this@InfoSolicitante,"No se encontro información del  Usuario ${id}", Toast.LENGTH_LONG).show()
                    }


                }

            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@InfoSolicitante,"Falló la Consulta"+ error.message, Toast.LENGTH_LONG).show()
            }

        }
        dbReference.addValueEventListener(postListen)

    }


    @SuppressLint("MissingInflatedId")
    fun mostrarInfo() {
        val builder = AlertDialog.Builder(this)
        val inflater = layoutInflater
        builder.setTitle("Ingresa tu Usuario ID")
        val dialogLayout = inflater.inflate(R.layout.alert_dialog_edittext, null)
        val edtUser = dialogLayout.findViewById<EditText>(R.id.edtUserIdAlert)
        builder.setView(dialogLayout)
        builder.setPositiveButton("Aceptar") { dialogInterface, i ->    consultaBD(edtUser.text.toString())

        }
        builder.setNegativeButton("Cancelar"){ dialog: DialogInterface, which ->
            Toast.makeText(applicationContext,"Cancelar", Toast.LENGTH_SHORT).show()
        }
        builder.show()

    }


    // funcion para enviar un mensaje de alerta en pantalla
    fun alertDialog(context:Context, mensaje: String){
        val builder = AlertDialog.Builder(ContextThemeWrapper(this,R.style.AlertDialogCustom))
        builder.setTitle("Mensaje Importante ")
        builder.setMessage(mensaje)
        //builder.setPositiveButton("OK", DialogInterface.OnClickListener(function = positive)

        builder.setPositiveButton(android.R.string.yes) { dialog: DialogInterface, which ->
            Toast.makeText(applicationContext, android.R.string.yes, Toast.LENGTH_SHORT).show()
        }


        builder.show()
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