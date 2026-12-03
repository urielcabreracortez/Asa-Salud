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
import com.example.asa_salud.databinding.ActivityBuscarRecomendacionesBinding


class BuscarRecomendaciones: AppCompatActivity(), RadioGroup.OnCheckedChangeListener {
    private lateinit var binding: ActivityBuscarRecomendacionesBinding
    private lateinit var adapter: AdaptadorBuscar
    private lateinit var viewModel: BuscarViewModel
    lateinit var mytool: Toolbar


    var rdFecha: RadioButton? = null
    var rdNombre: RadioButton? = null
    var radioGroup: RadioGroup? = null
    var rdButton = ""

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBuscarRecomendacionesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        radioGroup = findViewById(R.id.rdGroup)
        rdNombre = findViewById(R.id.rd_nombre)
        rdFecha = findViewById(R.id.rd_fecha)
        radioGroup?.setOnCheckedChangeListener(this)

        // con este codigo podemos inflar el toolbar
        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)



        viewModel = ViewModelProvider(this)[BuscarViewModel::class.java]

        binding.btnContinuar.setOnClickListener {
            if (rdButton == "Fecha") {
                binding.edtFecha.visibility = View.VISIBLE
            } else if (rdButton == "Nombre") {
                binding.edtNombrePaciente.visibility = View.VISIBLE
            }
            binding.rdFecha.visibility = View.INVISIBLE
            binding.rdNombre.visibility = View.INVISIBLE
            binding.btnContinuar.visibility = View.INVISIBLE
            binding.btnBuscar.visibility = View.VISIBLE
            // aqui hacemos que se habilite la flecha de return
            actionBar?.setDisplayHomeAsUpEnabled(true)
            mytool.setNavigationOnClickListener(View.OnClickListener {
                val intent_inicio = Intent(this, BuscarRecomendaciones::class.java)
                startActivity(intent_inicio)
            })
        }

        binding.btnBuscar.setOnClickListener {
            var name = binding.edtNombrePaciente.text.toString()
            var date = binding.edtFecha.text.toString()

            if (name.isEmpty()){
                viewModel.obtenerPorFecha(date)
                println("fecha tiene: $date")
            }else if(date.isEmpty()){
                viewModel.obtenerPorNombre(name)
                println("nombre tiene: $name")
            }else{
                Toast.makeText(this, "Hay que llenar los campos requeridos", Toast.LENGTH_SHORT).show()
            }

            viewModel.listaRecom.observe(this) { recomendaciones ->
                if (!recomendaciones.isEmpty()) {
                    setupRecyclerView(recomendaciones)

                } else  {
                    binding.edtNombrePaciente.setText("")
                    binding.edtFecha.setText("")
                   // Toast.makeText(this, "No se encontraron resultados", Toast.LENGTH_SHORT).show()


                }

            }

        }
        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)


        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, Menu::class.java)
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
            val intent = Intent(this, BibliotecaRecomendaciones::class.java)
            intent.putExtra("paciente",name)
            startActivity(intent)

        })
    }
    // esta funcion nos dice que rd button fue presionado
    override fun onCheckedChanged(group: RadioGroup?, checkedId: Int) {
        when (checkedId) {
            rdFecha?.id -> rdButton = "Fecha"
            rdNombre?.id -> rdButton = "Nombre"
        }
    }

}


