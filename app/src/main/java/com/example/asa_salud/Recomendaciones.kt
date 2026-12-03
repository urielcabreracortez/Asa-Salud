package com.example.asa_salud

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.ContextThemeWrapper
import android.view.View
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import com.example.asa_salud.databinding.ActivityRecomendacionBinding
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.UUID

class Recomendaciones : ComponentActivity(){

    lateinit var binding : ActivityRecomendacionBinding
    private  lateinit var  viewModel: RecomendacionesViewModel
    var objRecomendar = Recomendacion()
    lateinit var person: Paciente
    var uniqueID : String = ""

    lateinit var mytool: Toolbar

    @RequiresApi(Build.VERSION_CODES.O)
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivityRecomendacionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // con este codigo podemos inflar el toolbar
        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.PendientesApoyador::class.java)
            startActivity(intent_inicio)
        })

        // crear y obtener instancias del modelo y mantener el ciclo de vida con sus cambios
        viewModel = ViewModelProvider(this)[RecomendacionesViewModel::class.java]

        val paciente = intent.getStringExtra("paciente")
        if (paciente != null){
            println("llego  paciente : $paciente") // si tiene el nombre
            viewModel.obtenerDatosPaciente(paciente)
        }else {
            println("Error NO llego  paciente : $paciente")
            //throw IllegalArgumentException("No hay Información para Mostrar")
        }
        viewModel.paciente.observe(this){ datos ->

            if(datos.isNotEmpty()){

               person = datos[0] // aqui burlamos la lista porque siempre va haber un solo paciente en la lista
                val format = DateTimeFormatter.ofPattern("dd-MM-yyyy")
                val date = LocalDate.now().format(format)
                 uniqueID = UUID.randomUUID().toString()
                println("bandera en Recomendaciones:$datos con fecha $date y nombre ${person?.nombre} ")

                binding.headline.setText(person?.nombre.toString())
                binding.indicator1.setText(person?.edad.toString())
                binding.txtGenero.setText(person?.genero.toString())
                binding.txtEnfermedad.setText(person?.enfermedad.toString())
                binding.headline3.setText(date.toString())
                binding.headline4.setText(uniqueID)

            }else {
                Toast.makeText(this,"No se encontraron resultados", Toast.LENGTH_SHORT).show()
                println("Super error ")
            }

        }

        binding.btnRecomendar.setOnClickListener {
           val recomendacion =  binding.bodyText.text.toString()
            cargarDatos(person, recomendacion )
        }

        binding.btnback.setOnClickListener {
            if ( binding.btnback.isEnabled == true){
                val intent_inicio = Intent(this, com.example.asa_salud.Menu::class.java)
                startActivity(intent_inicio)
            }

        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun cargarDatos(paciente: Paciente, reco : String) {
        val format = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        val date = LocalDate.now().format(format)
        // aqui se construye el objeto real de la cita colicitante
        objRecomendar = Recomendacion(
            id = uniqueID,
            fecha = date,
            nombre = paciente.nombre,
            edad = paciente.edad,
            genero = paciente.genero,
            enfermedad = paciente.enfermedad,
            recomendacion = reco
        )
        try {
            val mensaje = "Recuerda que una vez enviada la Recomendación ya no podrás editarla"
            alertDialog(this,mensaje)


        }catch (e : Exception){
            println(" ha ocurrido un error ..!${e.message}")
        }


    }

    // funcion para enviar un mensaje de alerta en pantalla
    fun alertDialog(context:Context, mensaje: String){
        val builder = AlertDialog.Builder(ContextThemeWrapper(this,R.style.AlertDialogCustom))
        builder.setTitle("¿ No Olvidas Nada ?")
        builder.setMessage(mensaje)
        //builder.setPositiveButton("OK", DialogInterface.OnClickListener(function = positive)

        builder.setPositiveButton(android.R.string.ok) { dialog: DialogInterface, which ->
            //Toast.makeText(applicationContext, android.R.string.yes, Toast.LENGTH_SHORT).show()
            try {
                viewModel.enviarRecomendacion(objRecomendar)
                binding.bodyText.setText("")
                binding.headline.setText("")
                binding.indicator1.setText("")
                binding.txtGenero.setText("")
                binding.txtEnfermedad.setText("")
                binding.headline3.setText("")
                binding.headline4.setText("")
                binding.btnback.isEnabled = true


            }catch(e: Exception){
                println(" ha ocurrido un error ..! ${e.message}")
            }
            val message = "Se ha Enviado la Recomendación"
            val duration = Toast.LENGTH_SHORT
            val toast = Toast.makeText(this, message,duration)
            toast.show()

        }
        builder.setNegativeButton(android.R.string.cancel) { dialog: DialogInterface, which ->
            Toast.makeText(applicationContext, android.R.string.cancel, Toast.LENGTH_SHORT).show()
            //binding.bodyText.setText("")
        }
        builder.show()
    }

}


