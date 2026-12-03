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
import com.example.asa_salud.databinding.ActivityRecomendacionSearchBinding
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.UUID

class BibliotecaRecomendaciones: ComponentActivity() {



    lateinit var binding : ActivityRecomendacionSearchBinding
    private  lateinit var  viewModel: RecomendacionesViewModel
    var objRecomendar = Recomendacion()
    lateinit var person: Paciente
    lateinit var recomendacion : Recomendacion
    var uniqueID : String = ""

    lateinit var mytool: Toolbar

    @RequiresApi(Build.VERSION_CODES.O)
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        binding = ActivityRecomendacionSearchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // con este codigo podemos inflar el toolbar
        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.BuscarRecomendaciones::class.java)
            startActivity(intent_inicio)
        })

        // crear y obtener instancias del modelo y mantener el ciclo de vida con sus cambios
        viewModel = ViewModelProvider(this)[RecomendacionesViewModel::class.java]

        val paciente = intent.getStringExtra("paciente")
        if (paciente != null){
            println("llego  paciente : $paciente") // si tiene el nombre
            viewModel.obtenerDatosRecomendacion(paciente)
        }else {
            println("Error NO llego  paciente : $paciente")
            //throw IllegalArgumentException("No hay Información para Mostrar")
        }
        viewModel.listaRecomendaciones.observe(this){ datos ->

            if(datos.isNotEmpty()){

                recomendacion = datos[0] // aqui burlamos la lista porque siempre va haber un solo paciente en la lista
                println("bandera en Recomendaciones:$datos  nombre ${recomendacion?.nombre} ")

                binding.headline.setText(recomendacion.nombre)
                binding.indicator1.setText(recomendacion.edad)
                binding.txtGenero.setText(recomendacion.genero)
                binding.txtEnfermedad.setText(recomendacion.enfermedad)
                binding.headline3.setText(recomendacion.fecha)
                binding.headline4.setText(recomendacion.id)
                binding.bodyText.setText(recomendacion.recomendacion)


            }else {
               // Toast.makeText(this,"No se encontraron resultados", Toast.LENGTH_SHORT).show()
                println("No se encontraron resultados ")
            }

        }


    }



}
