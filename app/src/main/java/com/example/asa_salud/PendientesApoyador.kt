package com.example.asa_salud

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Toast
import android.widget.Toolbar
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.asa_salud.databinding.ActivityCitasPendientesBinding
import com.example.asa_salud.databinding.ActivityPendientesApoyadorBinding

class PendientesApoyador: AppCompatActivity() {

    private lateinit var binding: ActivityPendientesApoyadorBinding
    private  lateinit var adapter : AdaptadorPendientesA
    private  lateinit var  viewModel: CitasPViewModel

    lateinit var mytool: Toolbar
    var citaEdit = CitaSolicitante()


    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPendientesApoyadorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[CitasPViewModel::class.java]

            binding.edtTipoConsulta.visibility = View.GONE
            binding.btnActualizarApoyador.visibility= View.GONE

        binding.btnBuscarApoyador.setOnClickListener{
            var name =  binding.edtNombreApoyador.text.toString()
            viewModel.obtenerPendientesA(name)


            viewModel.listaCitas.observe(this){ citas ->
                if(citas.isEmpty()){
                    //Toast.makeText(this,"No se encontraron resultados", Toast.LENGTH_SHORT).show()
                    binding.edtNombreApoyador.setText("")

                }else {

                    setupRecyclerView(citas)
                    //adapter.compareDate()
                    binding.edtNombreApoyador.isEnabled = false
                    binding.edtTipoConsulta.visibility = View.VISIBLE
                    binding.btnActualizarApoyador.visibility= View.VISIBLE

                }

            }

        }

        binding.btnActualizarApoyador.setOnClickListener{
            // citaEdit es un objeto  declarado en esta clase y hace referencia al constructor cita()

            citaEdit.consulta = binding.edtTipoConsulta.text.toString()

            viewModel.actualizarCita(citaEdit)



            // actualizar el recyclerview
            adapter.notifyDataSetChanged()

            binding.edtTipoConsulta.setText("")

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

    private fun setupRecyclerView(listaCitas: List<CitaSolicitante>) {

        adapter = AdaptadorPendientesA(listaCitas, ::actualizarTarea,::irCita)
        binding.rvCitas.adapter = adapter

    }

    fun irCita(paciente: String){
        viewModel.atenderCita(paciente)
        viewModel.navigateToDetail.observe(this, Observer { navigate ->
            val name = navigate
            println("navigate tiene: $name") // si tiene el nombre
            val intent = Intent(this, Recomendaciones::class.java)
            intent.putExtra("paciente",name)
            startActivity(intent)

        })
    }
    fun actualizarTarea(cita : CitaSolicitante){
        // estos son objetos
        citaEdit = cita


        binding.edtTipoConsulta.setText(citaEdit.consulta)
    }


}

