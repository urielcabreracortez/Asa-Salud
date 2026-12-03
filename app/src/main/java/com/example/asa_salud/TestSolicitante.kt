package com.example.asa_salud

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.text.TextUtils
import android.util.Log
import android.view.ContextThemeWrapper
import android.view.View
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.compose.material3.Text
import androidx.lifecycle.MutableLiveData
import com.example.asa_salud.databinding.ActivityReproductorBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.snapshot.Index
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await
import java.util.UUID

class TestSolicitante: ComponentActivity() {
    lateinit var mytool: Toolbar
    lateinit var dbReference: DatabaseReference
    lateinit var database: FirebaseDatabase
    lateinit var db : FirebaseFirestore
    lateinit var auth: FirebaseAuth
    lateinit var binding: ActivityReproductorBinding
    var  edtID: EditText?=null
    var  edtSistolica: EditText?=null
    var  edtDiastolica: EditText?=null
    var  edtFecha: EditText?=null
    var  edtHora: EditText?=null
    var txtNivel: TextView?=null

    lateinit var btnGuardar : Button
    var nombreUser =""
    var fecha = ""
    var titulo = ""
    var message = ""
    var sistolica =""
    var diastolica = ""
    var identificador = ""
    var hora = ""
    var  s : Int = 0
    var d : Int = 0
    var level = ""


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReproductorBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setContentView(R.layout.activity_test)


        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)

        edtID = findViewById(R.id.edtUserId)
        edtSistolica = findViewById(R.id.edtSistolica)
        edtDiastolica = findViewById(R.id.edtDiastolica)
        edtHora = findViewById(R.id.edtHora)
        edtFecha = findViewById(R.id.edtFecha)
        txtNivel = findViewById(R.id.txtGlucosa)
        btnGuardar = findViewById(R.id.btnGuardar)

        // instanciamos la BD
         db = Firebase.firestore

        database = FirebaseDatabase.getInstance()
        auth = FirebaseAuth.getInstance()

        // rcuperamos los datos del activity anterior
        val bundle = intent.extras
        // aqui lo que se esta recuperando es el nombre del usuario
        nombreUser = bundle?.getString("usuario").toString()

        //btn para validar la informacion
        btnGuardar.setOnClickListener{

            //Recuperamos info
            val  sistolica = edtSistolica?.text.toString()
            val diastolica = edtDiastolica?.text.toString()
            val identificador = edtID?.text.toString()
            if(!TextUtils.isEmpty(identificador) && !TextUtils.isEmpty(sistolica) && !TextUtils.isEmpty(diastolica)) {
                var integer = 0
                var integer2 = 0
                try {
                    integer  = sistolica.toInt()
                    integer2 = diastolica.toInt()
                    val  level =niveles(integer,integer2)
                    txtNivel?.setText(level)
                    if(level != "Error"){


                        // buscamos en la BD Solicitantes si el User coincide con el Id ingresado
                        verificaUser(identificador)

                    }else{
                        titulo = "Alerta"
                        message = "Verifique sus Niveles de Glucosa"
                        alertDialog(this, message, titulo)
                    }
                  //  edtSistolica?.setText("")
                   // edtDiastolica?.setText("")


                } catch (e: NumberFormatException) {
                    titulo = "Error "
                    message = "No se Pudo Convertir el Valor ${e.message}"
                    alertDialog(this, message, titulo)
                }

            }else {
                 titulo = " Aviso"
                 message = " ningun campo debe estar vacio "
                alertDialog(this,message, titulo )
            }


        }

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.SaludEmocional::class.java)
            startActivity(intent_inicio)
        })
    }

    fun verificaUser (id:String) {
        var usId : String = ""
        var sintoma : String = " "
        var name : String = ""
        var  bdlista : MutableList<String> = mutableListOf()

        // vamos a buscar el User Id para corroborar los datos y poder dar acceso
        dbReference = database.getReference().child("Solicitantes")
        val postListen: ValueEventListener
        postListen = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                // aqui iteramos para ir recorriendo la biblioteca por usuarios
                for (postSnapshot in snapshot.children) {
                    // aqui recuperamos el nombre principal
                     usId = postSnapshot.key.toString()
                    if (usId.equals(id)) {
                         sintoma = postSnapshot.child("enfermedad").value.toString()
                        name = postSnapshot.child("nombre").value.toString()
                        bdlista.add(sintoma)
                        bdlista.add(name)
                        break
                    }
                        usId = ""
                        continue


                }
                // aqui acaba el for y regresa lo que encontro o lo que no encontro
                bdlista.add(usId)

             //  agregarBD(bdlista)
                subirBD(bdlista)


            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(
                    this@TestSolicitante,
                    "Falló la Consulta" + error.message,
                    Toast.LENGTH_LONG
                ).show()
            }


        }
        dbReference.addValueEventListener(postListen)

    }

    fun subirBD(lista : MutableList<String>){
        //Recuperamos info
        val sistolica = edtSistolica?.text.toString()
        val  diastolica = edtDiastolica?.text.toString()
        val  identificador = edtID?.text.toString()
        val hora = edtHora?.text.toString()
        val fecha = edtFecha?.text.toString()
        val nivel = txtNivel?.text.toString()
        var sintoma = lista.get(0)
        var name = lista.get(1)
        var id = UUID.randomUUID().toString()
        val registro = hashMapOf(
            "nombre" to name,
            "usuarioID" to identificador,
            "sistolica" to sistolica,
            "diastolica" to diastolica,
            "hora" to hora,
            "fecha" to fecha,
            "nivel" to nivel,
            "sintoma" to sintoma,
            "id" to id,

        )
        try {
            db.collection("Registros").document(id).set(registro)
            Toast.makeText(this@TestSolicitante,"Subida exitosa:",Toast.LENGTH_LONG).show()
            edtSistolica?.setText("")
            edtDiastolica?.setText("")
            edtHora?.setText("")
            edtFecha?.setText("")
            txtNivel?.setText("")

        }catch(e:Exception){
            e.printStackTrace()
            Toast.makeText(this@TestSolicitante,"Falló la Subida del archivo: ${e.message} ",Toast.LENGTH_LONG).show()
        }


    }
    fun agregarBD(lista : MutableList<String> ){
        //Recuperamos info
        val sistolica = edtSistolica?.text.toString()
        val  diastolica = edtDiastolica?.text.toString()
        val  identificador = edtID?.text.toString()
        val hora = edtHora?.text.toString()
        val fecha = edtFecha?.text.toString()
        val nivel = txtNivel?.text.toString()


        var hashMap: HashMap<String, Any> = HashMap()
        hashMap["sistolica"]= sistolica
        hashMap["diastolica"]= diastolica
        hashMap["nivel"]= nivel

        if (lista[0] == "" ){
            titulo = "Error"
            message = "El Usuario: $identificador No existe"
            alertDialog(this, message, titulo)

        }else{
            var sintoma = lista.get(0)
            var usID = lista.get(1)
            var date = ""
            var usId = ""
            // vamos a buscar el User Id para corroborar los datos y poder dar acceso
            dbReference = database.getReference().child("Registros")
            val postListen: ValueEventListener
            postListen = object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {

                        for (postSnapshot in snapshot.children) {
                            // aqui recuperamos info principal
                             usId = postSnapshot.key.toString()
                             date  = postSnapshot.child(fecha).key.toString()
                            if (usId.equals(usID) && date.equals(fecha)) {
                                usID = usId
                                break
                            }
                            usId = ""
                            date = ""

                        }
                    val userBD = dbReference.child(usID)
                    userBD.child("enfermedad").setValue(sintoma)
                    userBD.child(fecha +"/"+ hora).setValue(hashMap).addOnSuccessListener {
                       // Toast.makeText(this@TestSolicitante,"Datos subidos a la Base de Datos con Éxito ",Toast.LENGTH_LONG).show()

                    }.addOnFailureListener{ e->
                        Toast.makeText(this@TestSolicitante,"Falló la Subida del archivo: ${e.message} ",Toast.LENGTH_LONG).show()
                    }

                }


                override fun onCancelled(error: DatabaseError) {
                    Toast.makeText(this@TestSolicitante,"Falló la Consulta"+ error.message, Toast.LENGTH_LONG).show()
                }

            }
            dbReference.addValueEventListener(postListen)


        }


    }


fun niveles ( sis: Int, dias:Int ):String{

    var nivel = ""
    if ( (sis < 80) || (dias  < 60)){
        titulo = " Advertencia "
        message = " Su presión se encuentra en un rango bajo: ( HIPOTENSIÓN )"
        nivel = "HIPOTENSION"
        alertDialog(this,message, titulo )
    }else if ((sis >= 80  && sis <=120 )  && (dias >= 60 &&  dias <=80)){
        titulo = " Aviso"
        message = " Su presión se encuentra en un rango Normal: (NORMAL)"
        nivel = "NORMAL"
        alertDialog(this,message, titulo )
    }else if ((sis >= 120  && sis <= 129)  &&  (dias < 80)) {
        titulo = " Advertencia "
        message = " Su presión se encuentra en un rango Elevado: (Tome su medicamento o Consulte a su médico )"
        nivel = "ELEVADA"
        alertDialog(this, message, titulo)
    }else if((sis >= 130  && sis <= 139)  && ( dias >= 80 &&  dias <= 89)){
        titulo = " Alerta "
        message = " Su presión se encuentra en un rango de Hipertensión N1: (Consulte a su médico )"
        nivel = "HIPERTENSION N1"
        alertDialog(this, message, titulo)
    }else if((sis >= 140) && (dias >= 90)){
        titulo = " Urgencia "
        message = " Su presión se encuentra en un rango de Hipertensión N2: (Consulte a su médico URGENTE )"
        nivel = "HIPERTENSION N2"
        alertDialog(this, message, titulo)
    }else if ((sis > 180) || (dias > 120)){
        titulo = " Emergencia "
        message = " Su presión se encuentra en Crisis de Hipertensión: (Acuda a un Hospital EMERGENCIA )"
        nivel = "HIPERTENSION N2"
        alertDialog(this, message, titulo)

    }else {
        titulo = " Mensaje "
        message = " Verifique sus Niveles de Glucosa "
        nivel = "Error"
        alertDialog(this, message, titulo)
    }
    return nivel
}

    // funcion para enviar un mensaje de alerta en pantalla
    fun alertDialog(context: Context, mensaje: String, title: String){
        val builder = AlertDialog.Builder(ContextThemeWrapper(this,R.style.AlertDialogCustom))
        builder.setTitle(title)
        builder.setMessage(mensaje)
        //builder.setPositiveButton("OK", DialogInterface.OnClickListener(function = positive)

        builder.setPositiveButton("Aceptar") { dialog: DialogInterface, which ->
           // Toast.makeText(applicationContext, "Aceptar", Toast.LENGTH_SHORT).show()

        }
        builder.show()
    }

    fun calendario(v:View?) {
        val selectedCalendar = Calendar.getInstance()
        val year = selectedCalendar.get(Calendar.YEAR)
        val month = selectedCalendar.get(Calendar.MONTH)
        val day = selectedCalendar.get(Calendar.DAY_OF_MONTH)

        fecha = "${day}-${month+1}-${year}"

        val listener = android.app.DatePickerDialog.OnDateSetListener{ view: DatePicker?, year: Int, month: Int, dayOfMonth: Int ->
            edtFecha?.setText("${dayOfMonth}-${month+1}-${year}")
        }
        android.app.DatePickerDialog(this@TestSolicitante, listener, year, month, day).show()

    }

}