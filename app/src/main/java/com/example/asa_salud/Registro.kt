package com.example.asa_salud

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.transition.Visibility
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Registro : ComponentActivity(), View.OnClickListener {
    var txtNombre: EditText?=null
    var txtCorreo: EditText?=null
    var txtPassword: EditText?=null
    var txtMatricula: EditText?=null
    var txtTelefono: EditText?=null
    var txtTelSec: EditText?=null
    var txtCedula: EditText?=null
    var txtEspecialidad: EditText?=null
    var txtTitulo: EditText?=null
    var txtConsultorio: EditText?=null
    var check : CheckBox?=null
    var btnM : CheckBox?=null
    var btnF : CheckBox?=null
    var btnO : CheckBox?=null
    var txtGenero : TextView?=null
    var generoBD = ""
    var Id = ""
    var categoria = "apoyador"
    // agregamos variables para usar la BD de firebase
    lateinit var progressBar: ProgressBar
    lateinit var dbReference: DatabaseReference
    lateinit var database: FirebaseDatabase
    lateinit var auth: FirebaseAuth
    lateinit var person: Paciente

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)
// se recuperan los datos de la vista para registrar la info en fire base o la bd local
        txtNombre =  findViewById(R.id.edtNombre)
        txtCorreo =  findViewById(R.id.edtCorreo)
        txtPassword= findViewById(R.id.edtPassword)
        check = findViewById(R.id.checkDoctor)
        txtMatricula = findViewById(R.id.edtMatricula)
        txtTelefono =  findViewById(R.id.edtTelefono)
        txtTelSec = findViewById(R.id.edtTelSecundario)
        txtTitulo=  findViewById(R.id.edtTitulo)
        txtConsultorio = findViewById(R.id.edtConsultorio)
        txtCedula = findViewById(R.id.edtCedula)
        txtEspecialidad = findViewById(R.id.edtEspecialidad)

        btnF = findViewById(R.id.btnFemenino)
        btnM = findViewById(R.id.btnMasculino)
        btnO = findViewById(R.id.btnOmitir)
        txtGenero = findViewById(R.id.txtGenero)
        // creamos una instancia para la BD de fire base
        progressBar = findViewById(R.id.progressBar)
        database = FirebaseDatabase.getInstance()
        auth = FirebaseAuth.getInstance()

        // referencia para leer o escribir en una ubicacion
        dbReference = database.reference.child("Apoyadores")


    }




    // funcion que mandara a la vista de inicio de sesion al registrar usuario en fire base
    fun Register (view: View){
        NewCount ( )
    }
    fun NewCount ( ){
        var nombre = txtNombre?.text.toString()
        var correo = txtCorreo?.text.toString()
        var password = txtPassword?.text.toString()
        var matricula = txtMatricula?.text.toString()
        var telefono = txtTelefono?.text.toString()
        var telSec = txtTelSec?.text.toString()
        var titulo = txtTitulo?.text.toString()
        var especialidad = txtEspecialidad?.text.toString()
        var cedula = txtCedula?.text.toString()
        var consultorio = txtConsultorio?.text.toString()

            if ( TextUtils.isEmpty(matricula)){
                Id = cedula
            }else {
                Id=matricula
            }

            if (!TextUtils.isEmpty(nombre) && !TextUtils.isEmpty(correo) && !TextUtils.isEmpty(password) && !TextUtils.isEmpty(telefono)) {
                progressBar.visibility = View.VISIBLE
                auth.createUserWithEmailAndPassword(correo, password)
                    .addOnCompleteListener(this) { task ->
                        if (task.isComplete) {
                            val user: FirebaseUser? = auth.currentUser
                            verifyEmail(user)

                            // val userBD = dbReference.child(user?.uid.toString())
                            val userBD = dbReference.child(Id)
                            userBD.child("nombre").setValue(nombre)
                            userBD.child("correo").setValue(correo)
                            userBD.child("password").setValue(password)
                            userBD.child("emergencia").setValue(telSec)
                            userBD.child("telefono").setValue(telefono)
                            userBD.child("genero").setValue(generoBD)
                            // datos  extras en caso de ser medico o especialista

                            userBD.child("titulo").setValue(titulo)
                            userBD.child("especialidad").setValue(especialidad)
                            // userBD.child("cedula").setValue(cedula)
                            userBD.child("consultorio").setValue(consultorio)
                            userBD.child("categoria").setValue(categoria)
                            action()
                        }

                    }
            }else{
                Toast.makeText(this, "Los Campos NO pueden estar vacios ", Toast.LENGTH_LONG).show()
            }


    }
    fun action(){
        startActivity(Intent(this, MainActivity::class.java))
    }
    fun verifyEmail(user: FirebaseUser?){
        user?.sendEmailVerification()
            ?.addOnCompleteListener(this){
                task->
                if(task.isComplete){
                    Toast.makeText(this, "Correo de verificación enviado", Toast.LENGTH_LONG).show()
                }else{
                    Toast.makeText(this, "Error Correo de verificación NO  enviado", Toast.LENGTH_LONG).show()
                }
            }
    }

    // funcion que regresa a la vista de iniciar sesion o vista principal
fun IniciarSesion (view: View){
    val btn_regresar = findViewById<Button>(R.id.btnRegresar)
    btn_regresar.setOnClickListener {
        val intent_inicio = Intent(this, MainActivity::class.java)
        startActivity(intent_inicio)
    }
}
    // funcion que va a insertar usuarios en una bd local
    fun Insertar(view: View){
        var conexion = SQLite(this, "usuarios", null, 1 )
        var baseDatos = conexion.writableDatabase

        var nombre = txtNombre?.text.toString()
        var correo = txtCorreo?.text.toString()
        var password = txtPassword?.text.toString()
      //  var edad = txtEdad?.text.toString()
        //var peso = txtPeso?.text.toString()
        //var estatura = txtEstatura?.text.toString()

        if(nombre.isEmpty() == false && correo.isEmpty() == false && password.isEmpty() == false ){
            var register = ContentValues()
            register.put("nombre",nombre)
            register.put("correo",correo)
            register.put("password",password)
           // register.put("edad",edad)
            //register.put("peso",peso)
           // register.put("estatura",estatura)
            baseDatos.insert("registro",null,register)
            txtNombre?.setText("")
            txtCorreo?.setText("")
            txtPassword?.setText("")
           // txtEdad?.setText("")
            //txtPeso?.setText("")
           // txtEstatura?.setText("")
            Toast.makeText(this," Se Registro Exitosamente", Toast.LENGTH_LONG).show()


        }else{
            Toast.makeText(this,"Los Campos Son Obligatorios", Toast.LENGTH_LONG).show()
        }
    }

    override fun onClick(v: View?) {
        val opcion = check?.isChecked
        val hombre = "hombre"
        val mujer = "mujer"
        val otro = "reservado"
        if (btnM?.isChecked == true){
            txtGenero?.setText(hombre)
            generoBD = hombre
        }else if(btnF?.isChecked == true){
            txtGenero?.setText(mujer)
            generoBD = mujer
        }else if(btnO?.isChecked == true){
            txtGenero?.setText(otro)
            generoBD = otro
        }
        if ( opcion == true){
            // aqui tenemos que habilitar los editText
            txtCedula?.visibility = View.VISIBLE
           // txtTitulo?.visibility = View.VISIBLE
            //txtEspecialidad?.visibility = View.VISIBLE
            txtConsultorio?.visibility = View.VISIBLE

            categoria = "medico/especialista"
           // Toast.makeText(this,"seleccionaste el check", Toast.LENGTH_LONG).show()
        }else{
            // solo el registro es para apoyadores estudiantes
            txtCedula?.visibility = View.INVISIBLE
            //txtTitulo?.visibility = View.INVISIBLE
            //txtEspecialidad?.visibility = View.INVISIBLE
            txtConsultorio?.visibility = View.INVISIBLE

        }
    }
}