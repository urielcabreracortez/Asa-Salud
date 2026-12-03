package com.example.asa_salud

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.asa_salud.AdaptadorCita.ViewHolder
import org.w3c.dom.Text

class AdaptadorCitaP(
    var listaCita : List<CitaSolicitante>
): RecyclerView.Adapter<AdaptadorCitaP.ViewHolder>() {

    class ViewHolder (itemView: View): RecyclerView.ViewHolder(itemView){

        val cvCita : CardView = itemView.findViewById(R.id.cvCitaP)
        val txtFecha : TextView = itemView.findViewById(R.id.txtFecha)
        val txtHora : TextView = itemView.findViewById(R.id.txtHora)
        val txtPaciente: TextView = itemView.findViewById(R.id.txtPaciente)
        val txtApoyador: TextView = itemView.findViewById(R.id.txtApoyador)
        val txtConsulta : TextView = itemView.findViewById(R.id.txtTipoConsulta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_rv_citas_ss, parent,false)
        return AdaptadorCitaP.ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return listaCita.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val cita_p = listaCita[position]
        holder.txtFecha.text = cita_p.fecha
        holder.txtHora.text= cita_p.hora
        holder.txtApoyador.text = cita_p.apoyador
        holder.txtPaciente.text = cita_p.paciente
        holder.txtConsulta.text = cita_p.consulta

    }


}