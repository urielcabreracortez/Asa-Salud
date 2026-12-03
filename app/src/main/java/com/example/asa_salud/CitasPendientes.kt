package com.example.asa_salud

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.view.ContextThemeWrapper
import android.view.View
import android.widget.EdgeEffect
import android.widget.EditText
import android.widget.Toast
import android.widget.Toolbar
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import com.example.asa_salud.databinding.ActivityCitasPendientesBinding

class CitasPendientes: AppCompatActivity() {

    private lateinit var binding: ActivityCitasPendientesBinding
    private  lateinit var adapter : AdaptadorCitaP
    private  lateinit var  viewModel: CitasPViewModel

    var citaEdit = Cita()

    lateinit var mytool: Toolbar



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCitasPendientesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[CitasPViewModel::class.java]

        binding.btnCitaA.setOnClickListener {
            binding.Lnbuscar.visibility = View.VISIBLE
            binding.LnbuscarII.visibility = View.GONE
            // aqui hacemos que se habilite la flecha de return
            actionBar?.setDisplayHomeAsUpEnabled(true)
            mytool.setNavigationOnClickListener(View.OnClickListener {
                val intent_inicio = Intent(this, CitasPendientes::class.java)
                startActivity(intent_inicio)
            })
        }
        binding.btnCitaB.setOnClickListener {
            binding.Lnbuscar.visibility = View.GONE
            val intent_inicio = Intent(this, BuscarRecomendacionesP::class.java)
            startActivity(intent_inicio)
        }

        binding.btnBuscarPaciente.setOnClickListener{
           var name =  binding.edtNombrePaciente.text.toString()
            viewModel.obtenerCitasPendientes(name)


                 viewModel.listaCitas.observe(this){ citas ->
                     if(citas.isEmpty()){
                        // Toast.makeText(this,"No se encontraron resultados",Toast.LENGTH_SHORT).show()
                         binding.edtNombrePaciente.setText("")

                     }else {
                         setupRecyclerView(citas)
                         binding.edtNombrePaciente.isEnabled = false
                     }

            }
        }


        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)




        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, ControlAgenda::class.java)
            startActivity(intent_inicio)
        })
    }


    private fun setupRecyclerView(listaCitas: List<CitaSolicitante>) {

            adapter = AdaptadorCitaP(listaCitas)
            binding.rvCitas.adapter = adapter

    }

}