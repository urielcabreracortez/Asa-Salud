package com.example.asa_salud

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import java.util.UUID

class RegistroSolicitantes: ComponentActivity(), View.OnClickListener{
    var txtUserId: EditText?=null
    var txtNombre: EditText?=null
    var txtCorreo: EditText?=null
    var txtPassword: EditText?=null
    var txtTelefono: EditText?=null
    var txtEdad: EditText?=null
    var btnM : CheckBox?=null
    var btnF : CheckBox?=null
    var btnO : CheckBox?=null
    var txtGenero : TextView?=null
    var generoBD = ""
    var categoria = ""
    var uniqueID : String = ""
    private  lateinit var  viewModel: RegistroViewModel
    // agregamos variables para usar la BD de firebase
    lateinit var progressBar: ProgressBar
    lateinit var dbReference: DatabaseReference
    lateinit var database: FirebaseDatabase
    lateinit var auth: FirebaseAuth
    lateinit var person: Paciente

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro_solicitante)
// se recuperan los datos de la vista para registrar la info en fire base o la bd local
        txtUserId = findViewById(R.id.edtUserId)
        txtNombre =  findViewById(R.id.edtNombre)
        txtCorreo =  findViewById(R.id.edtCorreo)
        txtPassword= findViewById(R.id.edtPassword)
        txtTelefono =  findViewById(R.id.edtTelefono)
        txtEdad = findViewById(R.id.edtEdad)


        btnF = findViewById(R.id.btnFemenino)
        btnM = findViewById(R.id.btnMasculino)
        btnO = findViewById(R.id.btnOmitir)
        txtGenero = findViewById(R.id.txtGenero)
        // creamos una instancia para la BD de fire base
        progressBar = findViewById(R.id.progressBar)
        database = FirebaseDatabase.getInstance()
        auth = FirebaseAuth.getInstance()
        spiner_opciones()
        // referencia para leer o escribir en una ubicacion
        dbReference = database.reference.child("Solicitantes")

        // crear y obtener instancias del modelo y mantener el ciclo de vida con sus cambios
        viewModel = ViewModelProvider(this)[RegistroViewModel::class.java]


    }

    // funcion que mandara a la vista de inicio de sesion al registrar usuario en fire base
    fun Register (view: View){
        NewCount ( )
    }
    fun NewCount ( ){
        var Id = txtUserId?.text.toString()
        var nombre = txtNombre?.text.toString()
        var correo = txtCorreo?.text.toString()
        var password = txtPassword?.text.toString()
        var telefono = txtTelefono?.text.toString()
        var edad = txtEdad?.text.toString()
        uniqueID = UUID.randomUUID().toString()
        try {
            person = Paciente(
               id = uniqueID,
               correo = correo,
                telefono = telefono,
                nombre =nombre,
                genero = generoBD,
                password = password,
                enfermedad = categoria,
                usuario = Id,
                edad= edad,
            )

        }catch (e : Exception){
            println(" ha ocurrido un error ..!${e.message}")
        }


        if(!TextUtils.isEmpty(Id) && !TextUtils.isEmpty(nombre) && !TextUtils.isEmpty(correo) && !TextUtils.isEmpty(password)  && !TextUtils.isEmpty(telefono)){
            progressBar.visibility = View.VISIBLE
            auth.createUserWithEmailAndPassword(correo,password)
                .addOnCompleteListener(this){
                        task->
                    if (task.isComplete){
                        val user: FirebaseUser?=auth.currentUser
                        verifyEmail(user)
                     //   val userBD = dbReference.child(user?.uid.toString())
                        val userBD = dbReference.child(Id)
                        userBD.child("nombre").setValue(nombre)
                        userBD.child("correo").setValue(correo)
                        userBD.child("password").setValue(password)
                        userBD.child("telefono").setValue(telefono)
                        userBD.child("genero").setValue(generoBD)
                        userBD.child("enfermedad").setValue(categoria)
                        userBD.child("edad").setValue(edad)
                        action()
                        viewModel.enviarPaciente(person)
                    }

                }
        }

    }
    fun action(){
        startActivity(Intent(this, SesionSolicitante::class.java))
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






    fun spiner_opciones () {
        val spinner: Spinner = findViewById(R.id.spinner_Enfermedad)
        //val items = listOf("opcion1","opcion2")
        val items = resources.getStringArray(R.array.categoria_enfermedad)
        val adapter = ArrayAdapter(this, R.layout.spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItem = items[position]
                categoria = selectedItem.toString()
                  //Toast.makeText(this@RegistroSolicitantes,"Has seleccionado: ${categoria}", Toast.LENGTH_LONG).show()


            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                Toast.makeText(
                    this@RegistroSolicitantes,
                    "Porfavor Seleccione una Opcion",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
    override fun onClick(v: View?) {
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

    }
    // funcion que regresa a la vista de iniciar sesion o vista principal
    fun cancelar (view: View){
        val btn_regresar = findViewById<Button>(R.id.btnRegresar)
        btn_regresar.setOnClickListener {
            val intent_inicio = Intent(this, SesionSolicitante::class.java)
            startActivity(intent_inicio)
        }
    }


}