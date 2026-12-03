package com.example.asa_salud

import android.annotation.SuppressLint
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.asa_salud.databinding.ActivityCalendarioCitasBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class CalendarioCitas: AppCompatActivity()  {
    private lateinit var binding : ActivityCalendarioCitasBinding
    private  lateinit var adapter : AdaptadorCita
    private  lateinit var  viewModel: CitaViewModel

    var citaEdit = Cita()

    lateinit var mytool: Toolbar

    var  edtNombre: EditText?=null
    var  edtFecha: EditText?=null
    var edtHora:EditText?=null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalendarioCitasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        edtFecha = findViewById(R.id.edtFecha)
        edtHora = findViewById(R.id.edtHora)

        viewModel = ViewModelProvider(this)[CitaViewModel::class.java]

        viewModel.listaCitas.observe(this){ citas ->
            setupRecyclerView(citas)

        }

        binding.btnRegistrarCita.setOnClickListener{
            if ( binding.edtNombreApoyador.text.toString() == ""){
                Toast.makeText(this, "Los Campos NO Deben estar Vacios", Toast.LENGTH_SHORT).show()
            }else {
                val cita = Cita(
                    nombre = binding.edtNombreApoyador.text.toString(),
                    fecha = binding.edtFecha.text.toString(),
                    hora = binding.edtHora.text.toString()

                )

               // aqui es para agregar a la BD
                viewModel.agregarCita(cita)

                binding.edtFecha.setText("")
                binding.edtHora.setText("")
            }
        }

        binding.btnActualizarCita.setOnClickListener{
            // citaEdit es un objeto  declarado en esta clase y hace referencia al constructor cita()
            citaEdit.fecha = ""
            citaEdit.hora = ""

            citaEdit.fecha = binding.edtFecha.text.toString()
            citaEdit.hora = binding.edtHora.text.toString()

            viewModel.actualizarCita(citaEdit)

            // actualizar el recyclerview
            adapter.notifyDataSetChanged()

            binding.edtFecha.setText("")
            binding.edtHora.setText("")

        }


        // con este codigo podemos inflar el toolbar
        mytool =  findViewById(R.id.toolbar)
        setActionBar(mytool)



        // añadimos funcion cuando se haga click en el
        edtHora?.setOnClickListener{showTimePikerDialog()}




        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, Menu::class.java)
            startActivity(intent_inicio)
        })
    }

    private fun setupRecyclerView(listaCitas: List<Cita>) {
            adapter = AdaptadorCita(listaCitas, ::borrarCita, ::actualizarTarea)
        binding.rvCitas.adapter = adapter
    }

    fun borrarCita(id: String){
        viewModel.borrarCita(id)
    }
fun actualizarTarea(cita : Cita){
   // estos son objetos
    citaEdit = cita

    binding.edtHora.setText(citaEdit.hora)
    binding.edtFecha.setText(citaEdit.fecha)

}
    private fun showTimePikerDialog() {
        val timePicker = TimePickerFragment{TiempoSeleccionado(it)}

        timePicker.show(supportFragmentManager, "time")
    }
   private fun TiempoSeleccionado(time:String){

       edtHora?.setText("${time}")
   }
    fun calendario(v:View?) {
        val selectedCalendar = Calendar.getInstance()
        val year = selectedCalendar.get(Calendar.YEAR)
        var month = selectedCalendar.get(Calendar.MONTH)
        var day = selectedCalendar.get(Calendar.DAY_OF_MONTH)


        //fecha = "${day}-${month+1}-${year}"

        val listener = android.app.DatePickerDialog.OnDateSetListener{ view: DatePicker?, year: Int, month: Int, dayOfMonth: Int ->
            val mesFormateado = String.format("%02d", month + 1)
            val diaFormateado = String.format("%02d", dayOfMonth)

            edtFecha?.setText("${diaFormateado}-${mesFormateado}-${year}")

            println("bandera la fecha seleccionada: ${edtFecha?.text.toString()}")


        }

        android.app.DatePickerDialog(this@CalendarioCitas, listener, year, month, day).show()

    }



}