package com.example.asa_salud

import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class AdaptadorPendientesA(
    var listaCita : List<CitaSolicitante>,
    var onActualizarClick: (CitaSolicitante) -> Unit,
    var onAsignarCLick: (String)->Unit

): RecyclerView.Adapter<AdaptadorPendientesA.ViewHolder>() {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val cvCita: CardView = itemView.findViewById(R.id.cvCitaP)
        val txtFecha: TextView = itemView.findViewById(R.id.txtFecha)
        val txtHora: TextView = itemView.findViewById(R.id.txtHora)
        val txtPaciente: TextView = itemView.findViewById(R.id.txtPaciente)
        val txtApoyador: TextView = itemView.findViewById(R.id.txtApoyador)
        val txtConsulta: TextView = itemView.findViewById(R.id.txtTipoConsulta)
        val imgVerde: ImageView = itemView.findViewById(R.id.imgVerde)
        val imgAmarillo: ImageView = itemView.findViewById(R.id.imgAmarillo)
        val imgRojo: ImageView = itemView.findViewById(R.id.imgRojo)
        val imgAsignar: ImageView = itemView.findViewById(R.id.vectorAssignament)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AdaptadorPendientesA.ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_rv_citas_p, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {

        return listaCita.size

    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onBindViewHolder(holder: AdaptadorPendientesA.ViewHolder, position: Int) {
        val format = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        val d2 = LocalDate.now().format(format)

        val cita_p = listaCita[position]
        val date1 = cita_p.fecha
        val d1 = date1.format(format)
        holder.txtFecha.text = cita_p.fecha
        holder.txtHora.text = cita_p.hora
        holder.txtApoyador.text = cita_p.apoyador
        holder.txtPaciente.text = cita_p.paciente
        holder.txtConsulta.text = cita_p.consulta
        holder.imgAmarillo.visibility = View.GONE
        holder.imgVerde.visibility = View.GONE
        holder.imgRojo.visibility = View.GONE
        val compare = comparaFechas(d1 , d2)
        if(compare == "igual"){
            holder.imgAsignar.isEnabled = true
        }else {
            holder.imgAsignar.isEnabled = false
        }
        when (compare){
           "mayor" ->  holder.imgRojo.visibility = View.VISIBLE
           "may" ->  holder.imgRojo.visibility = View.VISIBLE
           "menor" ->  holder.imgVerde.visibility = View.VISIBLE
           "igual" ->  holder.imgAmarillo.visibility = View.VISIBLE
        }

        holder.imgAsignar.setOnClickListener{
            onAsignarCLick(cita_p.paciente)
        }
        holder.cvCita.setOnClickListener {

            onActualizarClick(cita_p)

        }

    }

    private fun comparaFechas(date1: String, date2: String): String {
        // date 1 es la fecha de la BD y date 2 es la fecha del sistema
        // formato dd-MM-YYYY
        var d1 = ""
        var m1 = ""
         var y1 = ""
         var dia1 = ""
         var  mes1 = ""
         var year1 = ""

        for (i in 0..date1.length){
            when (i){
                0 -> d1 = date1[i].toString()
                1 -> dia1 = d1 + date1[i].toString()
                3 -> m1 = date1[i].toString()
                4 -> mes1 = m1 + date1[i].toString()
                8 -> y1 = date1[i].toString()
                9 -> year1 = y1 + date1[i].toString()
            }

        }

        var d2 = ""
        var m2 = ""
        var y2 = ""
        var dia2 = ""
        var  mes2 = ""
        var year2 = ""

        for (i in 0..date2.length) {
            when (i) {
                0 -> d2 = date2[i].toString()
                1 -> dia2 = d2 + date2[i].toString()
                3 -> m2 = date2[i].toString()
                4 -> mes2 = m2 + date2[i].toString()
                8 -> y2 = date2[i].toString()
                9 -> year2 = y2 + date2[i].toString()

            }
        }
        var day = dia2.compareTo(dia1)
        var month = mes2.compareTo(mes1)
        var year = year2.compareTo(year1)
        println(" el dia es: $day el mes es: $month el año es: $year")
        var result : String
        // devuelve negativo si dia2 es menor a dia 1
        // devuelve positivo si dia2 es mayor a dia1
        if(day > 0 && month < 0 && year < 0){
            println("la fecha $date2 es menor a $date1")

            result = "menor"
        }else if (day > 0 || month > 0){
            println("la fecha $date2 es mayor a $date1")
        result = "mayor"

        } else if(day < 0 && month <= 0 && year <= 0){
            println("la fecha $date2 es menor a $date1")
            result = "menor"

        } else if(day < 0 && month < 0 && year >= 0) {
            println("la fecha $date2 es mayor a $date1")
            result = "may"
        } else if(day == 0 && month == 0 && year == 0){
            println("la fecha $date2 es igual a $date1")
            result = "igual"
        }else{
            println("las fechas tienen algun error $date2 y $date1")
            result=""
        }
        return result
    }


    //personas : List<CitaSolicitante>
    @RequiresApi(Build.VERSION_CODES.O)
    fun compareDate() {
        val personas = listaCita
        var date1: String
        val format = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        val d2 = LocalDate.now().format(format)
        for (i in personas.indices) {
            val persona = personas[i]
            date1 = "20-08-2025"
            //println("la fecha $i  es : $date1")
            val d1 = date1.format(format)

            if (d1==d2) {

            }
        }
    }
}

