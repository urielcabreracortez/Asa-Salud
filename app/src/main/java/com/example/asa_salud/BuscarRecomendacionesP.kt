package com.example.asa_salud

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import android.widget.Toolbar
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.asa_salud.databinding.ActivityBuscarRecomendacionespBinding

class BuscarRecomendacionesP: AppCompatActivity(){
    private lateinit var binding: ActivityBuscarRecomendacionespBinding
    private lateinit var adapter: AdaptadorBuscar
    private lateinit var viewModel: BuscarViewModel
    lateinit var mytool: Toolbar


    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBuscarRecomendacionespBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // con este codigo podemos inflar el toolbar
        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)



        viewModel = ViewModelProvider(this)[BuscarViewModel::class.java]


        binding.btnBuscar.setOnClickListener {
            var name = binding.edtNombrePaciente.text.toString()

                viewModel.obtenerPorNombre(name)
                println("nombre tiene: $name")



            viewModel.listaRecom.observe(this) { recomendaciones ->
                if (!recomendaciones.isEmpty()) {
                    setupRecyclerView(recomendaciones)

                } else  {
                    binding.edtNombrePaciente.setText("")
                }

            }

        }
        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)


        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, CitasPendientes::class.java)
            startActivity(intent_inicio)
        })

    }
    private fun setupRecyclerView(listaRecom: List<Recomendacion>) {

        adapter = AdaptadorBuscar(listaRecom,::irCita)
        binding.rvRecomendaciones.adapter = adapter

    }

    fun irCita(paciente: String){
        viewModel.atenderCita(paciente)
        viewModel.navigateToDetail.observe(this, Observer { navigate ->
            val name = navigate
            println("navigate tiene: $name") // si tiene el nombre
            val intent = Intent(this, BibliotecaRecomendacionesP::class.java)
            intent.putExtra("paciente",name)
            startActivity(intent)

        })
    }

}