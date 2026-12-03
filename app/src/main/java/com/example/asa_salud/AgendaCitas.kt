package com.example.asa_salud

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.view.ContextThemeWrapper
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.activity.ComponentActivity
import androidx.cardview.widget.CardView
import androidx.lifecycle.ViewModelProvider
import com.example.asa_salud.databinding.ActivityAgendaCitasBinding

open class AgendaCitas: ComponentActivity(), RadioGroup.OnCheckedChangeListener {
    lateinit var binding : ActivityAgendaCitasBinding
    private  lateinit var adapter : AdaptadorAgenda
    private  lateinit var  viewModel: AgendaSViewModel

    lateinit var mytool: Toolbar

    var citaEdit = CitaSolicitante()


    var  edtSintomas: EditText?=null
    var rdPresencial : RadioButton? = null
    var rdLinea :  RadioButton?=null
    var radioGroup: RadioGroup?=null
    var rdButton = ""
    var cita_s =Cita()



    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAgendaCitasBinding.inflate(layoutInflater)
        setContentView(binding.root)

        radioGroup = findViewById(R.id.rdGroup)
        rdLinea = findViewById(R.id.rd_linea)
        rdPresencial = findViewById(R.id.rd_presencial)
        edtSintomas = findViewById(R.id.edtSintomas)
        radioGroup?.setOnCheckedChangeListener(this)

        // con este codigo podemos inflar el toolbar
        mytool = findViewById(R.id.toolbar)
        setActionBar(mytool)

        // aqui hacemos que se habilite la flecha de return
        actionBar?.setDisplayHomeAsUpEnabled(true)
        mytool.setNavigationOnClickListener(View.OnClickListener {
            val intent_inicio = Intent(this, com.example.asa_salud.ControlAgenda::class.java)
            startActivity(intent_inicio)
        })

        viewModel = ViewModelProvider(this)[AgendaSViewModel::class.java]

        viewModel.listaCitas.observe(this) { agenda ->
            setupRecyclerView(agenda)

        }


        val btnSig = findViewById<Button>(R.id.btnSiguiente)
        val cvSiguiente = findViewById<CardView>(R.id.cv_siguiente)
        val cvConfirmar = findViewById<CardView>(R.id.cv_confirmar)

        btnSig.setOnClickListener {

            if (rdButton == "") {
                Toast.makeText(this, "Elige una Opcion de Cita", Toast.LENGTH_SHORT).show()
            } else {
                cvSiguiente.visibility = View.GONE
                cvConfirmar.visibility = View.VISIBLE

            }


        }


    }

    // aqui va vigado con la class AdaptadorAgenda
    private fun setupRecyclerView(listaCitas: List<Cita>) {
        adapter = AdaptadorAgenda(listaCitas, ::cargarDatos, ::borrarCita)
        binding.rvCitas.adapter = adapter
    }

    fun borrarCita(id: String){
        viewModel.borrarCita(id)
    }

    private fun cargarDatos(cita: Cita) {
        // hay que declarar las variables como globales
        val cvConfirmar = findViewById<CardView>(R.id.cv_confirmar)
        val lyConfirmar : ScrollView = findViewById(R.id.lyConfirmarCita)
        // estos son objetos
        cita_s = cita

        // aqui se construye el objeto real de la cita colicitante
        citaEdit = CitaSolicitante(
            consulta = rdButton,
            sintomas = binding.edtSintomas.text.toString(),
            apoyador = cita_s.nombre,
            hora = cita_s.hora,
            fecha = cita_s.fecha
        )

        binding.tvHoraLy.setText(citaEdit.hora)
        binding.tvFechaLy.setText(citaEdit.fecha)
        binding.tvNombreApoyadorly.setText(citaEdit.apoyador)
        binding.tvConsultaLy.setText(citaEdit.consulta)
        binding.tvSintomasLy.setText(citaEdit.sintomas)
        // jugamos con las vistas
        cvConfirmar.visibility = View.GONE
        lyConfirmar.visibility = View.VISIBLE

        binding.btnEnviarCitaLy.setOnClickListener{
            var  titulo = "Importante"
            var  message = "Para Enviar Tu Cita Ingresa Tu Nombre Completo"
            alertDialog(this, message, titulo)

        }
        binding.btnCancelarLy.setOnClickListener{
            val intent_agenda= Intent(this, AgendaCitas::class.java)
            startActivity(intent_agenda)
        }

    }

    // esta funcion nos dice que rd button fue presionado
    override fun onCheckedChanged(group: RadioGroup?, checkedId: Int) {
      when(checkedId){
          rdLinea?.id -> rdButton = "Linea"
          rdPresencial?.id -> rdButton = "Presencial"
      }
    }
    // funcion para enviar un mensaje de alerta en pantalla
    @SuppressLint("MissingInflatedId")
    fun alertDialog(context: Context, mensaje: String, title: String){
        val builder = AlertDialog.Builder(ContextThemeWrapper(this,R.style.AlertDialogCustom))
        val view = layoutInflater.inflate(R.layout.alert_dialog_agenda_s,null)
        builder.setTitle(title)
        builder.setMessage(mensaje)
        builder.setView(view)
        // aqui creamos el dialogo para que aparezca el mensaje
        val dialog = builder.create()
        dialog.show()

        // llamamos los edit para recuperar la info
        val edtName = view.findViewById<EditText>(R.id.edtNombre)
        val btnAgendar = view.findViewById<Button>(R.id.btnAgendar)
        btnAgendar.setOnClickListener{
            viewModel.agendarCita(edtName.text.toString(),citaEdit)
            borrarCita(cita_s.id)
            // con este hide desaparecemos el alert
            dialog.hide()
            val intent_agenda= Intent(this, AgendaCitas::class.java)
            startActivity(intent_agenda)
        }

    }


}