package com.example.asa_salud

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.EditText
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import com.example.asa_salud.databinding.ActivityExpedienteBinding
import kotlin.io.println

class Expediente: ComponentActivity() {
    lateinit var mytool: Toolbar
    lateinit var binding: ActivityExpedienteBinding
    private lateinit var adapter: AdaptadorExpediente
    private lateinit var viewModel: ExpedienteViewModel



    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExpedienteBinding.inflate(layoutInflater)
        setContentView(binding.root)


        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)

        viewModel = ViewModelProvider(this)[ExpedienteViewModel::class.java]

            // rcuperamos los datos del activity anterior
            val bundle = intent.extras
            // aqui lo que se esta recuperando es el id del usuario
            val  datos = bundle?.getString("usuario")
           // binding.edtNombreUser.setText(datos)
            println("datos tiene: $datos")

        binding.btnConsultar.setOnClickListener {
            var edtUser = binding.edtNombreUser.text.toString()
            println("edtUser tiene: $edtUser")
             if(edtUser != null  ){
                 viewModel.obtenerPorID(edtUser)
             }else{
                 Toast.makeText(this, "No pueden estar los campos vacios", Toast.LENGTH_SHORT).show()
             }

            viewModel.listaRegis.observe(this) { registros ->
                if (!registros.isEmpty()) {
                    setupRecyclerView(registros)

                } else  {
                    binding.edtNombreUser.setText("")
                    // Toast.makeText(this, "No se encontraron resultados", Toast.LENGTH_SHORT).show()


                }

            }

        }

        binding.btnRegistrar.setOnClickListener {
            val intent_inicio = Intent(this, TestSolicitante::class.java)
            startActivity(intent_inicio)
        }
        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.InfoSolicitante::class.java)
           // intent_inicio.putExtra("usuario",datos)
            startActivity(intent_inicio)
        })
    }

    private fun setupRecyclerView(listaReg: List<ExpedienteObj>) {

        adapter = AdaptadorExpediente(listaReg)
        binding.rvRegistros.adapter = adapter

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
            R.id.action_cerrar_sesion ->        startActivity(Intent(this, Principal::class.java))
        }
        return super.onOptionsItemSelected(item)
    }

    }



