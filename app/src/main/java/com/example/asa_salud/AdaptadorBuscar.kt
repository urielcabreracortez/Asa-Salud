package com.example.asa_salud

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class AdaptadorBuscar(
    var listaRecom : List<Recomendacion>,
    var onAsignarCLick: (String)->Unit
): RecyclerView.Adapter<AdaptadorBuscar.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val cvRecomendar: CardView = itemView.findViewById(R.id.cvCitaR)
        val txtFecha: TextView = itemView.findViewById(R.id.txtFecha)
        val txtFolio: TextView = itemView.findViewById(R.id.txtfolio)
        val txtPaciente: TextView = itemView.findViewById(R.id.txtnombre)
        val imgAbrir: ImageView = itemView.findViewById(R.id.imgAbrir)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_rv_busqueda_r, parent, false)
        return AdaptadorBuscar.ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return listaRecom.size
    }

    override fun onBindViewHolder(holder: AdaptadorBuscar.ViewHolder, position: Int) {
        val cita_p = listaRecom[position]
        holder.txtFecha.text = cita_p.fecha
        holder.txtFolio.text = cita_p.id
        holder.txtPaciente.text = cita_p.nombre


        holder.imgAbrir.setOnClickListener{
            onAsignarCLick(cita_p.nombre)
        }

    }

}