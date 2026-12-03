package com.example.asa_salud

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import kotlin.reflect.KFunction1

class AdaptadorAgenda(
    var listaCita: List<Cita>,
    var onChangeData: (Cita) -> Unit,
    var onBorrarClick : (String) -> Unit

): RecyclerView.Adapter<AdaptadorAgenda.ViewHolder>() {

    class ViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){
        val cvCita : CardView = itemView.findViewById(R.id.cvCita)
        val tvFecha : TextView = itemView.findViewById(R.id.tvFecha)
        val tvHora : TextView = itemView.findViewById(R.id.tvHora)
        val tvNombre: TextView = itemView.findViewById(R.id.tvNombreApoyador)
        val btnAgendar : Button = itemView.findViewById(R.id.btnAgendar)
       // val cvConfirmar = itemView.findViewById<CardView>(R.id.cv_confirmar)
        //val lyConfirmar : LinearLayout = itemView.findViewById(R.id.lyConfirmarCita)
    }
    // aqui se crea y se visualiza el adaptador
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdaptadorAgenda.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_rv_citas_s, parent,false)
        return  ViewHolder(view)
    }

    // aqui se cargan los datos
    override fun onBindViewHolder(holder: AdaptadorAgenda.ViewHolder, position: Int) {
        val cita = listaCita[position]
        holder.tvFecha.text = cita.fecha
        holder.tvHora.text = cita.hora
        holder.tvNombre.text = cita.nombre
        holder.btnAgendar.setOnClickListener{
            onChangeData(cita)
            //onBorrarClick(cita.id)
          // aqui hay que mandar los datos a la nueva BD
          // holder.cvConfirmar.visibility = View.GONE
           // holder.lyConfirmar.visibility = View.VISIBLE
        }
        // revisar la ejecucion correcta de esta clase
        holder.cvCita.setOnClickListener{

        }
    }

    override fun getItemCount(): Int {
        return listaCita.size
    }
}